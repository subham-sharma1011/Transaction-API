package com.payment.service;

import com.payment.dto.TransactionRequest;
import com.payment.dto.TransactionResponse;
import jakarta.inject.Singleton;

import reactor.core.publisher.Mono;

public interface TransactionService {
    Mono<TransactionResponse> getTransactions(TransactionRequest request);
}
