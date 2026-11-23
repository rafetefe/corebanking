package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.transactionrequest;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRequestRepository extends CrudRepository<TransactionRequestEntity, UUID> {
    List<TransactionRequestEntity> findByUserId(UUID userId);
}
