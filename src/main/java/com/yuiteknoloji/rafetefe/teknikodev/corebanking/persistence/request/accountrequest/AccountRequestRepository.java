package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.request.accountrequest;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AccountRequestRepository extends ReactiveCrudRepository<AccountRequestEntity, UUID> {
}
