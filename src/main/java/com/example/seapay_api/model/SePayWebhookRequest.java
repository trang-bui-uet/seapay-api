package com.example.seapay_api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents incoming webhook payload from SePay.
 */
public record SePayWebhookRequest(
    @JsonProperty("id") Long id,
    @JsonProperty("gateway") String gateway,
    @JsonProperty("transactionDate") String transactionDate,
    @JsonProperty("accountNumber") String accountNumber,
    @JsonProperty("code") String code,
    @JsonProperty("content") String content,
    @JsonProperty("transferType") String transferType,
    @JsonProperty("transferAmount") Long transferAmount,
    @JsonProperty("accumulated") Long accumulated,
    @JsonProperty("subAccount") String subAccount,
    @JsonProperty("referenceCode") String referenceCode,
    @JsonProperty("description") String description
) {
}
