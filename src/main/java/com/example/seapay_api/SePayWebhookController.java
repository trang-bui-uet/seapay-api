package com.example.seapay_api;

import com.example.seapay_api.config.SePayWebhookProperties;
import com.example.seapay_api.model.SePayWebhookRequest;
import com.example.seapay_api.service.SePayTransactionService;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Receives SePay webhook events.
 */
@RestController
@RequestMapping("/api/webhooks")
public class SePayWebhookController {
    private static final Logger LOGGER = LoggerFactory.getLogger(SePayWebhookController.class);
    private static final String APIKEY_PREFIX = "Apikey ";
    private final SePayWebhookProperties sePayWebhookProperties;
    private final SePayTransactionService sePayTransactionService;

    public SePayWebhookController(
        final SePayWebhookProperties sePayWebhookProperties,
        final SePayTransactionService sePayTransactionService
    ) {
        this.sePayWebhookProperties = sePayWebhookProperties;
        this.sePayTransactionService = sePayTransactionService;
    }

    /**
     * Handles webhook callback from SePay and returns success contract.
     *
     * @param authorizationHeader incoming authorization header
     * @param webhookRequest webhook data from SePay
     * @return success payload for SePay webhook delivery confirmation
     */
    @PostMapping("/sepay")
    public ResponseEntity<Map<String, Boolean>> receiveSePayWebhook(
        @RequestHeader(name = "Authorization", required = false) final String authorizationHeader,
        @RequestBody final SePayWebhookRequest webhookRequest
    ) {
        if (isConfiguredApiKey() && !isValidAuthorizationHeader(authorizationHeader)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("success", false));
        }
        LOGGER.info(
            "Received SePay webhook: id={}, transferType={}, transferAmount={}, referenceCode={}",
            webhookRequest.id(),
            webhookRequest.transferType(),
            webhookRequest.transferAmount(),
            webhookRequest.referenceCode()
        );
        sePayTransactionService.saveTransaction(webhookRequest);
        return ResponseEntity.ok(Map.of("success", true));
    }

    private boolean isConfiguredApiKey() {
        final String webhookApiKey = sePayWebhookProperties.getApiKey();
        return webhookApiKey != null && !webhookApiKey.isBlank();
    }

    private boolean isValidAuthorizationHeader(final String authorizationHeader) {
        final String webhookApiKey = sePayWebhookProperties.getApiKey();
        return (APIKEY_PREFIX + webhookApiKey).equals(authorizationHeader);
    }
}
