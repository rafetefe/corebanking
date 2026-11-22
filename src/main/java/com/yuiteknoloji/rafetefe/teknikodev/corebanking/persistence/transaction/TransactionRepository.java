package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.transaction;

import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface TransactionRepository extends CrudRepository<TransactionRepository, UUID> {
}
