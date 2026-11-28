package com.yuiteknoloji.rafetefe.teknikodev.corebanking.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.PostgreTestBase;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.PhoneNumber;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.TcKimlik;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.boot.liquibase.autoconfigure.LiquibaseAutoConfiguration;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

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

        UserEntity user = new UserEntity("Ada", "Lovelace", TcKimlik.of("12345678901"), Instant.now(), "hash", PhoneNumber.of("+905551234567"));
        user.setId(UUID.randomUUID());
        userRepository.save(user).block();

        assertEquals(1, userRepository.findAll().collectList().block().size());
    }

    @Test
    void deleteUser(){
        assertEquals(0, userRepository.findAll().collectList().block().size());

        UserEntity user = new UserEntity("Ada", "Lovelace", TcKimlik.of("12345678901"), Instant.now(), "hash", PhoneNumber.of("+905551234567"));
        user.setId(UUID.randomUUID());
        userRepository.save(user).block();

        assertEquals(1, userRepository.findAll().collectList().block().size());

        UserEntity ue = userRepository.findByTcKimlik(TcKimlik.of("12345678901").toString()).block();
        userRepository.delete(ue).block();
        assertEquals(0, userRepository.findAll().collectList().block().size());
    }

    /*
    @Test
    void findByTcKimlikReturnsMatchingUserAsJson() {

        UserEntity sampleUser = new UserEntity(
                "Ada",
                "Lovelace",
                TcKimlik.of("12345678901"),
                Instant.now(),
                "hash",
                PhoneNumber.of("+905551234567")
        );

        userRepository.save(sampleUser).block();

        UserEntity readUser = userRepository.findByTcKimlik(sampleUser.getTcKimlik().toString()).block();
        assertEquals(sampleUser, readUser);

        webTestClient.get()
                .uri("/user/{tcKimlik}", sampleUser.getTcKimlik())
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
                .expectBody(UserEntity.class)
                .isEqualTo(sampleUser);
    }
     */
}
