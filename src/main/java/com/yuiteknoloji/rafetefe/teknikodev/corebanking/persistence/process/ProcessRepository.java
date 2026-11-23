package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.process;

import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface ProcessRepository extends CrudRepository<ProcessEntity, UUID> {
}
