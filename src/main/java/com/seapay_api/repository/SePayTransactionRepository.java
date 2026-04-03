package com.seapay_api.repository;

import com.seapay_api.model.SePayTransactionEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for SePay transactions.
 */
public interface SePayTransactionRepository extends JpaRepository<SePayTransactionEntity, Long> {
    List<SePayTransactionEntity> findTop100ByOrderByIdDesc();
}
