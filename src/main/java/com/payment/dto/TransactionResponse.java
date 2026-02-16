package com.payment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.payment.dto.responseJson.DateRange;
import com.payment.dto.responseJson.PaginationInfo;
import com.payment.dto.responseJson.Summary;
import com.payment.dto.responseJson.TransactionDtoDetail;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;

import java.io.Serializable;
import java.util.List;

@Serdeable
@Introspected
public class TransactionResponse implements Serializable {

    @JsonProperty("merchantId")
    private String merchantId;

    @JsonProperty("dateRange")
    private DateRange dateRange;

    @JsonProperty("summary")
    private Summary summary;

    @JsonProperty("transactions")
    private List<TransactionDtoDetail> transactions;

    @JsonProperty("pagination")
    private PaginationInfo paginationInfo;

    public TransactionResponse(String merchantId, DateRange dateRange, Summary summary,
            List<TransactionDtoDetail> transactions, PaginationInfo paginationInfo) {
        this.merchantId = merchantId;
        this.dateRange = dateRange;
        this.summary = summary;
        this.transactions = transactions;
        this.paginationInfo = paginationInfo;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public DateRange getDateRange() {
        return dateRange;
    }

    public Summary getSummary() {
        return summary;
    }

    public List<TransactionDtoDetail> getTransactions() {
        return transactions;
    }

    public PaginationInfo getPaginationInfo() {
        return paginationInfo;
    }
}
