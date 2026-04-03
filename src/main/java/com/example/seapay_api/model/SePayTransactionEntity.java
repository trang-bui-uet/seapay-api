package com.example.seapay_api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * Represents a persisted SePay webhook transaction.
 */
@Entity
@Table(name = "sepay_transactions")
public class SePayTransactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "sepay_transaction_id")
    private Long sePayTransactionId;
    private String gateway;
    private String transactionDate;
    private String accountNumber;
    private String code;
    @Column(length = 2000)
    private String content;
    private String transferType;
    private Long transferAmount;
    private Long accumulated;
    private String subAccount;
    private String referenceCode;
    @Column(length = 4000)
    private String description;
    private Instant receivedAt;

    public Long getId() {
        return id;
    }

    public Long getSePayTransactionId() {
        return sePayTransactionId;
    }

    public void setSePayTransactionId(final Long sePayTransactionId) {
        this.sePayTransactionId = sePayTransactionId;
    }

    public String getGateway() {
        return gateway;
    }

    public void setGateway(final String gateway) {
        this.gateway = gateway;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(final String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(final String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCode() {
        return code;
    }

    public void setCode(final String code) {
        this.code = code;
    }

    public String getContent() {
        return content;
    }

    public void setContent(final String content) {
        this.content = content;
    }

    public String getTransferType() {
        return transferType;
    }

    public void setTransferType(final String transferType) {
        this.transferType = transferType;
    }

    public Long getTransferAmount() {
        return transferAmount;
    }

    public void setTransferAmount(final Long transferAmount) {
        this.transferAmount = transferAmount;
    }

    public Long getAccumulated() {
        return accumulated;
    }

    public void setAccumulated(final Long accumulated) {
        this.accumulated = accumulated;
    }

    public String getSubAccount() {
        return subAccount;
    }

    public void setSubAccount(final String subAccount) {
        this.subAccount = subAccount;
    }

    public String getReferenceCode() {
        return referenceCode;
    }

    public void setReferenceCode(final String referenceCode) {
        this.referenceCode = referenceCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public Instant getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(final Instant receivedAt) {
        this.receivedAt = receivedAt;
    }
}
