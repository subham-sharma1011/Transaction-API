package com.payment.entity;

import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.core.annotation.Introspected;
import java.io.Serializable;
import java.time.Instant;

@MappedEntity("merchants")
@Introspected
public class Merchant implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(GeneratedValue.Type.AUTO)
    @MappedProperty("id")
    private Long id;

    @MappedProperty("merchant_id")
    private String merchantId;

    @MappedProperty("name")
    private String name;

    @MappedProperty("created_at")
    private Instant createdAt;

    public Merchant() {
    }

    public Merchant(String merchantId, String name) {
        this.merchantId = merchantId;
        this.name = name;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
