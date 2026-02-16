package com.payment.controller;

import com.payment.dto.TransactionRequest;
import reactor.core.publisher.Mono;
import com.payment.dto.TransactionResponse;
import com.payment.service.TransactionService;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.*;
import io.micronaut.validation.Validated;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.inject.Inject;
import jakarta.validation.constraints.Min;

import java.time.LocalDate;

@Controller("/api/v1/merchants")
@Validated
@Tag(name = "Transactions", description = "transaction management endpoints")

public class TransactionController {
    private TransactionService transactionService;

    @Inject
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }
    @Get("/{merchantId}/transactions")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Get merchant Transactions", description = "Retrieve merchant transactions by filtering and pagination")
    @ApiResponse(responseCode = "200", description = "Transactions retrieved successfully", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = TransactionResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid request parameters")
    @ApiResponse(responseCode = "404", description = "Merchant not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")

    public Mono<TransactionResponse> getTransactions(
            @Parameter(description = "MerchantId", example = "MCH-00001") @PathVariable String merchantId,

            @Parameter(description = "Page number", example = "0") @QueryValue(defaultValue = "0") @Min(0) Integer page,

            @Parameter(description = "Page-size", example = "30") @QueryValue(defaultValue = "20") @Min(1) Integer size,

            @Parameter(description = "startDate", example = "2025-11-12") @QueryValue LocalDate startDate,

            @Parameter(description = "End date (ISO format: YYYY-MM-DD)", example = "2025-11-18") @QueryValue LocalDate endDate,

            @Parameter(description = "Transaction status filter (optional)", example = "completed") @QueryValue @Nullable String status) {

        validateMerchant(merchantId);
        validateDateRange(startDate, endDate);

        TransactionRequest request = new TransactionRequest();
        request.setMerchantId(merchantId);
        request.setPage(page);
        request.setSize(size);
        request.setStartDate(startDate);
        request.setEndDate(endDate);
        request.setStatus(status);

        return transactionService.getTransactions(request);
    }

    private void validateMerchant(String merchantId) {
        if (merchantId == null || merchantId.trim().isEmpty()) {
            throw new IllegalArgumentException("Merchant id cannot be empty");
        }

    }

    private void validateDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date or end date cannot be empty");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date ");
        }
    }

}
