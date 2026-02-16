package com.payment.dto.projections;

import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import java.math.BigDecimal;

@Serdeable
@Introspected
public record DetailMapping(
        Long detail_id,
        String type,
        BigDecimal amount,
        String description) {
}
