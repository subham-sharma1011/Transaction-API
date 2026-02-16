package com.payment.dto;

import jakarta.annotation.Nullable;

import java.time.LocalDate;

@io.micronaut.serde.annotation.Serdeable
@io.micronaut.core.annotation.Introspected
public class TransactionRequest {
    private String merchantId;
    private Integer page;
    private Integer size;
    private LocalDate startDate;
    private LocalDate endDate;
    @Nullable
    private String status;

    public TransactionRequest() {
    }

    public TransactionRequest(String merchantId, Integer page, Integer size, LocalDate startDate, LocalDate endDate) {
        this.merchantId = merchantId;
        this.page = page;
        this.size = size;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Nullable
    public String getStatus() {
        return status;
    }

    public void setStatus(@Nullable String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "TransactionRequest{" +
                "merchantId='" + merchantId + '\'' +
                ", page=" + page +
                ", size=" + size +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", status='" + status + '\'' +
                '}';
    }
}
