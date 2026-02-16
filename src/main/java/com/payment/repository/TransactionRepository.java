package com.payment.repository;

import com.payment.dto.projections.DetailMapping;
import com.payment.dto.projections.StatusCountMapping;
import com.payment.dto.projections.TransactionMapping;
import com.payment.entity.TransactionMaster;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.data.annotation.Query;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import io.micronaut.data.repository.reactive.ReactorCrudRepository;
import io.micronaut.data.r2dbc.annotation.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Instant;

@R2dbcRepository(dialect = io.micronaut.data.model.query.builder.sql.Dialect.POSTGRES)
public interface TransactionRepository extends ReactorCrudRepository<TransactionMaster, Long> {
    // check if the merchant exists in the repository or not
    Mono<Boolean> existsByMerchantId(String merchantId);

    @Query(value = """
                SELECT t.txn_id, t.amount, t.currency, t.status, t.created_at AS timestamp, t.card_type, t.card_last4, t.acquirer, t.issuer
                FROM transaction_master t
                WHERE t.merchant_id = :merchantId
                  AND t.created_at >= :startDate
                  AND t.created_at <= :endDate
                  AND (:status IS NULL OR t.status = :status)
                ORDER BY t.created_at DESC
                LIMIT :size OFFSET :offset
            """)
    Flux<TransactionMapping> findTransactionsByFilters(
            String merchantId,
            Instant startDate,
            Instant endDate,
            @Nullable String status,
            Integer offset,
            Integer size);

    // find transaction detail using transaction ID
    @Query(value = """
                SELECT detail_id, type, amount, description
                FROM transaction_details
                WHERE txn_id = :txnId
                ORDER BY detail_id
            """)
    Flux<DetailMapping> findTransactionDetailsByTxnId(Long txnId);

    // find count of total number of transactions filters
    @Query(value = """
                SELECT COUNT(*)
                FROM transaction_master t
                WHERE t.merchant_id = :merchantId
                  AND t.created_at >= :startDate
                  AND t.created_at <= :endDate
                  AND (:status IS NULL OR t.status = :status)
            """)
    Mono<Long> countTransactionsByFilters(
            String merchantId,
            Instant startDate,
            Instant endDate,
            @Nullable String status);

    // Sum of transaction amounts
    @Query(value = """
                SELECT COALESCE(SUM(t.amount), 0)
                FROM transaction_master t
                WHERE t.merchant_id =:merchantId
                  AND t.created_at >= :startDate
                  AND t.created_at <= :endDate
                  AND (:status IS NULL OR t.status = :status)
            """)
    Mono<BigDecimal> sumTransactionAmount(
            String merchantId,
            Instant startDate,
            Instant endDate,
            @Nullable String status);

    // Count by status and return list of status according to their status
    @Query(value = """
                SELECT t.status, COUNT(*) AS count
                FROM transaction_master t
                WHERE t.merchant_id = :merchantId
                  AND t.created_at >= :startDate
                  AND t.created_at <= :endDate
                  AND (:status IS NULL OR t.status = :status)
                GROUP BY t.status
                ORDER BY COUNT(*) DESC
            """)
    Flux<StatusCountMapping> countByStatus(
            String merchantId,
            Instant startDate,
            Instant endDate,
            @Nullable String status);
}