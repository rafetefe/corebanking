package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public interface UserRepository extends ReactiveCrudRepository<UserEntity, UUID> {
    Mono<UserEntity> findByTcKimlik(String tcKimlik);

    Mono<UserEntity> findByPhoneNumber(String phoneNumber);
}
