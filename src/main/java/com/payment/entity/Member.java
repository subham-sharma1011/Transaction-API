package com.payment.entity;

import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.core.annotation.Introspected;

import java.io.Serializable;
import java.time.Instant;

@MappedEntity("members")
@Introspected
public class Member implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(GeneratedValue.Type.AUTO)
    @MappedProperty("member_id")
    private Long memberId;

    @MappedProperty("name")
    private String name;

    @MappedProperty("email")
    private String email;

    @MappedProperty("phone")
    private String phone;

    @MappedProperty("status")
    private String status;

    @MappedProperty("created_at")
    private Instant createdAt;

    @MappedProperty("updated_at")
    private Instant updatedAt;

    // Constructors
    public Member() {
    }

    public Member(String name, String email, String status) {
        this.name = name;
        this.email = email;
        this.status = status;
        this.createdAt = Instant.now();
    }

    // Getters and Setters
    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
        return "Member{" +
                "memberId=" + memberId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
