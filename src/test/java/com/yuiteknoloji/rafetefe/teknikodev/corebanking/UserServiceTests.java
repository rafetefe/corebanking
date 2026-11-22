package com.yuiteknoloji.rafetefe.teknikodev.corebanking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.submodel.TCKimlik;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.boot.liquibase.autoconfigure.LiquibaseAutoConfiguration;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;

import java.time.Instant;
import java.util.UUID;

@DataR2dbcTest
@ImportAutoConfiguration(LiquibaseAutoConfiguration.class)
public class UserServiceTests extends PostgreTestBase {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setupDb(){
        userRepository.deleteAll().block();
    }

    @Test
    void getUser(){
        assertEquals(0, userRepository.findAll().collectList().block().size());

        UserEntity user = new UserEntity("Ada", "Lovelace", "12345678901", Instant.now(), "hash", "+905551234567");
        user.setId(UUID.randomUUID());
        userRepository.save(user).block();

        assertEquals(1, userRepository.findAll().collectList().block().size());
    }

    @Test
    void deleteUser(){
        assertEquals(0, userRepository.findAll().collectList().block().size());

        UserEntity user = new UserEntity("Ada", "Lovelace", "12345678901", Instant.now(), "hash", "+905551234567");
        user.setId(UUID.randomUUID());
        userRepository.save(user).block();

        assertEquals(1, userRepository.findAll().collectList().block().size());

        UserEntity ue = userRepository.findByTcKimlik(new TCKimlik("12345678901").toString()).block();
        userRepository.delete(ue).block();
        assertEquals(0, userRepository.findAll().collectList().block().size());
    }
}
