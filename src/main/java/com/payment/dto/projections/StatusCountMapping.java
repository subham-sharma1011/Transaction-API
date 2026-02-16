package com.payment.dto.projections;

import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;

@Serdeable
@Introspected
public record StatusCountMapping(
        String status,
        Long count) {
}
