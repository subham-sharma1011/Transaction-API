package com.payment.service;

import com.payment.dto.TransactionRequest;
import com.payment.dto.TransactionResponse;
import com.payment.dto.responseJson.*;
import com.payment.dto.projections.DetailMapping;
import com.payment.dto.projections.StatusCountMapping;
import com.payment.dto.projections.TransactionMapping;
import com.payment.repository.TransactionRepository;
import jakarta.annotation.Nullable;
import jakarta.inject.Singleton;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Singleton
public class TransactionServiceImpl implements TransactionService {
        private final TransactionRepository transactionRepository;

        public TransactionServiceImpl(TransactionRepository transactionRepository) {
                this.transactionRepository = transactionRepository;
        }

        /**
         * Retrieves transactions for a merchant based on the provided filters.
         *
         * @param request the transaction request containing filters and pagination info
         * @return a transaction response containing the filtered transactions and
         *         summary
         */
        @Override
        public Mono<TransactionResponse> getTransactions(TransactionRequest request) {
                // verify if the merchant exists
                return transactionRepository.existsByMerchantId(request.getMerchantId())
                                .filter(Boolean::booleanValue)
                                .switchIfEmpty(Mono.error(new IllegalArgumentException(
                                                "Merchant with ID " + request.getMerchantId() + " does not exist.")))
                                .flatMap(exists -> fetchTransactionResponse(request));
        }

        private Mono<TransactionResponse> fetchTransactionResponse(TransactionRequest request) {
                // convert local date time to UTC instant
                DateRange dateRange = convertDateRangeToInstant(request.getStartDate(), request.getEndDate());
                Integer offset = request.getPage() * request.getSize();

                // fetch paginated transactions with filter
                Mono<List<TransactionDtoDetail>> transactionsMono = transactionRepository.findTransactionsByFilters(
                                request.getMerchantId(),
                                dateRange.getStartDate(),
                                dateRange.getEndDate(),
                                request.getStatus(),
                                offset,
                                request.getSize())
                                .flatMap(this::mapToTransactionDetail)
                                .collectList();

                // fetch summary
                Mono<Summary> summaryMono = calculateSummary(
                                request.getMerchantId(),
                                dateRange.getStartDate(),
                                dateRange.getEndDate(),
                                request.getStatus());

                // fetch total elements
                Mono<Long> totalElementsMono = transactionRepository.countTransactionsByFilters(
                                request.getMerchantId(),
                                dateRange.getStartDate(),
                                dateRange.getEndDate(),
                                request.getStatus());

                // Zip all async operations
                return Mono.zip(transactionsMono, summaryMono, totalElementsMono)
                                .map(tuple -> {
                                        List<TransactionDtoDetail> transactions = tuple.getT1();
                                        Summary summary = tuple.getT2();
                                        Long totalElements = tuple.getT3();

                                        long totalPages = (totalElements + request.getSize() - 1L) / request.getSize();

                                        PaginationInfo paginationInfo = new PaginationInfo(
                                                        request.getPage(),
                                                        request.getSize(),
                                                        totalPages,
                                                        totalElements);

                                        return new TransactionResponse(
                                                        request.getMerchantId(),
                                                        dateRange,
                                                        summary,
                                                        transactions,
                                                        paginationInfo);
                                });
        }

        private Mono<Summary> calculateSummary(String merchantID, Instant startDate, Instant endDate,
                        @Nullable String status) {
                Mono<Long> totalTransactionsMono = transactionRepository.countTransactionsByFilters(merchantID,
                                startDate,
                                endDate, status);
                Mono<BigDecimal> totalAmountMono = transactionRepository.sumTransactionAmount(merchantID, startDate,
                                endDate,
                                status);
                Mono<Map<String, Long>> byStatusMono = getTransactionCountByStatus(merchantID, startDate, endDate,
                                status);

                return Mono.zip(totalTransactionsMono, totalAmountMono, byStatusMono)
                                .map(tuple -> new Summary(tuple.getT1(), tuple.getT2(), "USD", tuple.getT3()));
        }

        private Mono<Map<String, Long>> getTransactionCountByStatus(String merchantID, Instant startDate,
                        Instant endDate,
                        @Nullable String status) {
                return transactionRepository.countByStatus(merchantID, startDate, endDate, status)
                                .collectList()
                                .map(statusCounts -> {
                                        Map<String, Long> result = new LinkedHashMap<>();
                                        for (StatusCountMapping row : statusCounts) {
                                                String statusValue = row.status();
                                                Long count = row.count();
                                                if (statusValue != null) {
                                                        result.put(statusValue, count);
                                                }
                                        }
                                        return result;
                                });
        }

        private DateRange convertDateRangeToInstant(LocalDate startDate, LocalDate endDate) {
                ZoneId utcZone = ZoneId.of("UTC");

                Instant startInstant = LocalDateTime.of(startDate, java.time.LocalTime.MIDNIGHT)
                                .atZone(utcZone)
                                .toInstant();

                Instant endInstant = LocalDateTime.of(endDate, java.time.LocalTime.MAX)
                                .atZone(utcZone)
                                .toInstant();

                return new DateRange(startInstant, endInstant);
        }

        private Mono<TransactionDtoDetail> mapToTransactionDetail(TransactionMapping txnData) {
                TransactionDtoDetail detail = new TransactionDtoDetail();
                detail.setTxnId(txnData.txn_id());
                detail.setAmount(txnData.amount());
                detail.setCurrency(txnData.currency());
                detail.setStatus(txnData.status());
                detail.setCardType(txnData.card_type());
                detail.setCardLast4(txnData.card_last4());
                detail.setAcquirer(txnData.acquirer());
                detail.setIssuer(txnData.issuer());

                // Fetch and set Transaction details if available
                Long txnId = detail.getTxnId();
                return getTransactionDetailInfo(txnId)
                                .map(details -> {
                                        detail.setDetails(details);
                                        return detail;
                                })
                                .defaultIfEmpty(detail); // Return detail even if no extra details found
        }

        private Mono<DetailInfo> getTransactionDetailInfo(long transactionId) {
                return transactionRepository.findTransactionDetailsByTxnId(transactionId)
                                .next() // Get first or empty
                                .map(firstDetail -> new DetailInfo(
                                                firstDetail.detail_id(),
                                                firstDetail.type(),
                                                firstDetail.amount(),
                                                firstDetail.description()));
        }
}
