package com.payment.dto.responseJson;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

@io.micronaut.serde.annotation.Serdeable
@io.micronaut.core.annotation.Introspected
public class DateRange {
    @JsonProperty("startDate")
    private Instant startDate;

    @JsonProperty("endDate")
    private Instant endDate;

    public DateRange() {
    }

    public DateRange(Instant startDate, Instant endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Instant getStartDate() {
        return startDate;
    }

    public void setStartDate(Instant startDate) {
        this.startDate = startDate;
    }

    public Instant getEndDate() {
        return endDate;
    }

    public void setEndDate(Instant endDate) {
        this.endDate = endDate;
    }
}
