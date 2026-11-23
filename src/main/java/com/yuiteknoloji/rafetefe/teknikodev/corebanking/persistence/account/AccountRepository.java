package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.UUID;

public interface AccountRepository extends ReactiveCrudRepository<AccountEntity, UUID> {
}
