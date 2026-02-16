package com.payment.entity;

import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.data.model.DataType;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

@io.micronaut.serde.annotation.Serdeable
@io.micronaut.core.annotation.Introspected
@MappedEntity("transaction_master")
public class TransactionMaster implements Serializable {
    @Id
    @GeneratedValue(GeneratedValue.Type.AUTO)
    @MappedProperty("txn_id")
    private Long txnId;

    @MappedProperty("merchant_id")
    private String merchantId;

    @MappedProperty("member_id")
    private Long memberId;

    @MappedProperty("amount")
    private BigDecimal amount;

    @MappedProperty("currency")
    private String currency;

    @MappedProperty("status")
    private String status;

    @MappedProperty("card_type")
    private String cardType;

    @MappedProperty("card_last4")
    private String cardLast4;

    @MappedProperty("acquirer")
    private String acquirer;

    @MappedProperty("issuer")
    private String issuer;

    @MappedProperty("created_at")
    private Instant createdAt;

    @MappedProperty("updated_at")
    private Instant updatedAt;

    // default constructor
    public TransactionMaster() {
    }

    public TransactionMaster(String merchantId, BigDecimal amount, String currency, String status) {
        this.merchantId = merchantId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public Long getTxnId() {
        return txnId;
    }

    public void setTxnId(Long txnId) {
        this.txnId = txnId;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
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

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "TransactionMaster{" +
                "txnId=" + txnId +
                ", merchantId=" + merchantId +
                ", memberId=" + memberId +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", status='" + status + '\'' +
                ", cardType='" + cardType + '\'' +
                ", cardLast4='" + cardLast4 + '\'' +
                ", acquirer='" + acquirer + '\'' +
                ", issuer='" + issuer + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
