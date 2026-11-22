package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account;

import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface AccountRepository extends CrudRepository<AccountEntity, UUID> {
}
