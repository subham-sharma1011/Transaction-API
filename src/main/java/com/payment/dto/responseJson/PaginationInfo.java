package com.payment.dto.responseJson;

import com.fasterxml.jackson.annotation.JsonProperty;

@io.micronaut.serde.annotation.Serdeable
@io.micronaut.core.annotation.Introspected
public class PaginationInfo {
    @JsonProperty("page")
    private Integer page;
    @JsonProperty("size")
    private Integer size;
    @JsonProperty("totalPages")
    private Long totalPages;
    @JsonProperty("totalElements")
    private Long totalElements;

    public PaginationInfo() {
    }

    public PaginationInfo(Integer page, Integer size, Long totalPages, Long totalElements) {
        this.page = page;
        this.size = size;
        this.totalPages = totalPages;
        this.totalElements = totalElements;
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

    public Long getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Long totalPages) {
        this.totalPages = totalPages;
    }

    public Long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(Long totalElements) {
        this.totalElements = totalElements;
    }
}
