package com.payment.dto.responseJson;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

@io.micronaut.serde.annotation.Serdeable
@io.micronaut.core.annotation.Introspected
public class DetailInfo {
    @JsonProperty("detailId")
    private Long detailId;
    @JsonProperty("type")
    private String type;
    @JsonProperty("amount")
    private BigDecimal amount;
    @JsonProperty("description")
    private String description;

    public DetailInfo() {
    }

    public DetailInfo(Long detailId, String type, BigDecimal amount, String description) {
        this.detailId = detailId;
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    public Long getDetailId() {
        return detailId;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }
}
