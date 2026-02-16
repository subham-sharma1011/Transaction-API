package com.payment.dto.responseJson;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@io.micronaut.serde.annotation.Serdeable
@io.micronaut.core.annotation.Introspected
public class TransactionDtoDetail implements Serializable {
    @JsonProperty("txnId")
    private Long txnId;

    @JsonProperty("amount")
    private BigDecimal amount;
    @JsonProperty("currency")
    private String currency;
    @JsonProperty("status")
    private String status;
    @JsonProperty("cardType")
    private String cardType;
    @JsonProperty("cardLast4")
    private String cardLast4;
    @JsonProperty("acquirer")
    private String acquirer;
    @JsonProperty("issuer")
    private String issuer;
    @JsonProperty("details")
    private DetailInfo details;

    public TransactionDtoDetail(Long txnId, BigDecimal amount, String currency, String status, String cardType,
            String cardLast4, String acquirer, String issuer) {
        this.txnId = txnId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.cardType = cardType;
        this.cardLast4 = cardLast4;
        this.acquirer = acquirer;
        this.issuer = issuer;
    }

    public TransactionDtoDetail() {

    }

    public long getTxnId() {
        return txnId;
    }

    public void setTxnId(Long txnId) {
        this.txnId = txnId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getCardLast4() {
        return cardLast4;
    }

    public void setCardLast4(String cardLast4) {
        this.cardLast4 = cardLast4;
    }

    public String getAcquirer() {
        return acquirer;
    }

    public void setAcquirer(String acquirer) {
        this.acquirer = acquirer;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public DetailInfo getDetails() {
        return details;
    }

    public void setDetails(DetailInfo details) {
        this.details = details;
    }
}
