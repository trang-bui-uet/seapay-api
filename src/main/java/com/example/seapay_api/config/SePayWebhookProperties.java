package com.example.seapay_api.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Holds SePay webhook configuration values from application properties.
 */
@ConfigurationProperties(prefix = "sepay.webhook")
public class SePayWebhookProperties {
    private String apiKey = "";

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(final String apiKey) {
        this.apiKey = apiKey;
    }
}
