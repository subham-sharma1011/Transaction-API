package com.payment.entity;

import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.data.model.DataType;

import java.io.Serializable;
import java.math.BigDecimal;

@io.micronaut.serde.annotation.Serdeable
@io.micronaut.core.annotation.Introspected
@io.micronaut.data.annotation.MappedEntity("transaction_details")
public class TransactionDetail implements Serializable {
    @Id
    @GeneratedValue(GeneratedValue.Type.AUTO)
    @MappedProperty("detail_id")
    private long detailId;

    @MappedProperty("txn_id")
    private long txnId;

    @MappedProperty("type")
    private String type;

    @MappedProperty("amount")
    private BigDecimal amount;

    @MappedProperty("description")
    private String description;

    public TransactionDetail() {

    }

    public TransactionDetail(long txnId, String type, BigDecimal amount, String description) {
        this.txnId = txnId;
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    public long getDetailId() {
        return detailId;
    }

    public void setDetailId(long detailId) {
        this.detailId = detailId;
    }

    public long getTxnId() {
        return txnId;
    }

    public void setTxnId(long txnId) {
        this.txnId = txnId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "TransactionDetail{" +
                "detailId=" + detailId +
                ", txnId=" + txnId +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                '}';
    }
}
