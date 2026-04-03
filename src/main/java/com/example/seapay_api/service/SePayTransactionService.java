package com.example.seapay_api.service;

import com.example.seapay_api.model.SePayTransactionEntity;
import com.example.seapay_api.model.SePayWebhookRequest;
import com.example.seapay_api.repository.SePayTransactionRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Handles persistence of SePay transactions.
 */
@Service
public class SePayTransactionService {
    private final SePayTransactionRepository sePayTransactionRepository;

    public SePayTransactionService(final SePayTransactionRepository sePayTransactionRepository) {
        this.sePayTransactionRepository = sePayTransactionRepository;
    }

    @Transactional
    public void saveTransaction(final SePayWebhookRequest webhookRequest) {
        final SePayTransactionEntity transactionEntity = mapToEntity(webhookRequest);
        sePayTransactionRepository.save(transactionEntity);
    }

    @Transactional(readOnly = true)
    public List<SePayTransactionEntity> getLatestTransactions() {
        return sePayTransactionRepository.findTop100ByOrderByIdDesc();
    }

    private SePayTransactionEntity mapToEntity(final SePayWebhookRequest webhookRequest) {
        final SePayTransactionEntity transactionEntity = new SePayTransactionEntity();
        transactionEntity.setSePayTransactionId(webhookRequest.id());
        transactionEntity.setGateway(webhookRequest.gateway());
        transactionEntity.setTransactionDate(webhookRequest.transactionDate());
        transactionEntity.setAccountNumber(webhookRequest.accountNumber());
        transactionEntity.setCode(webhookRequest.code());
        transactionEntity.setContent(webhookRequest.content());
        transactionEntity.setTransferType(webhookRequest.transferType());
        transactionEntity.setTransferAmount(webhookRequest.transferAmount());
        transactionEntity.setAccumulated(webhookRequest.accumulated());
        transactionEntity.setSubAccount(webhookRequest.subAccount());
        transactionEntity.setReferenceCode(webhookRequest.referenceCode());
        transactionEntity.setDescription(webhookRequest.description());
        transactionEntity.setReceivedAt(Instant.now());
        return transactionEntity;
    }
}
