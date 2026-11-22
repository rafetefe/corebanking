package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface UserRepository extends ReactiveCrudRepository<UserEntity, UUID> {
    Mono<UserEntity> getUserEntityByTcKimlik(String tcKimlik);
}
