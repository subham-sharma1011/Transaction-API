package com.payment.dto.projections;

import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import java.math.BigDecimal;
import java.time.Instant;

@Serdeable
@Introspected
public record TransactionMapping(
        Long txn_id,
        BigDecimal amount,
        String currency,
        String status,
        String card_type,
        String card_last4,
        String acquirer,
        String issuer,
        Instant timestamp) {
}
