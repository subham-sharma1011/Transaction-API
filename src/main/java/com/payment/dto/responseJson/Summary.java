package com.payment.dto.responseJson;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Map;

@io.micronaut.serde.annotation.Serdeable
@io.micronaut.core.annotation.Introspected
public class Summary {
    @JsonProperty("totalTransactions")
    private Long totalTransactions;

    @JsonProperty("totalAmount")
    private BigDecimal totalAmount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("ByStatus")
    private Map<String, Long> byStatus;

    public Summary() {
    }

    public Summary(Long totalTransactions, BigDecimal totalAmount, String currency, Map<String, Long> byStatus) {
        this.totalTransactions = totalTransactions;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.byStatus = byStatus;
    }

    public Long getTotalTransactions() {
        return totalTransactions;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getCurrency() {
        return currency;
    }

    public Map<String, Long> getByStatus() {
        return byStatus;
    }

}
