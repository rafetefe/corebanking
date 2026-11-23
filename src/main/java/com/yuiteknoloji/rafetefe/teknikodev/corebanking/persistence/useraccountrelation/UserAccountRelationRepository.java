package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.useraccountrelation;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface UserAccountRelationRepository extends CrudRepository<UserAccountRelationEntity, UUID> {
    List<UserAccountRelationEntity> findByUserId(UUID userId);
}
