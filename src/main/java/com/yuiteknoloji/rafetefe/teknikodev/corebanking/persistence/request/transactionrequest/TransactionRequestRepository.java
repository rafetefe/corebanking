package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.request.transactionrequest;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Repository
public interface TransactionRequestRepository extends ReactiveCrudRepository<TransactionRequestEntity, UUID> {
    Flux<TransactionRequestEntity> findByUserId(UUID userId);
}
