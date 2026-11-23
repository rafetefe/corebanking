package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.transactionrequest;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface TransactionRequestRepository extends CrudRepository<TransactionRequestEntity, UUID> {
    List<TransactionRequestEntity> findByUserId(UUID userId);
}
