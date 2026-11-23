package com.yuiteknoloji.rafetefe.teknikodev.corebanking;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
public class UserControllerTest extends PostgreTestBase {

    @Autowired
    private WebTestClient webTestClient;

    @Autowired
    private UserRepository userRepository;

    private UserEntity sampleUser;

    @BeforeEach
    void createSampleUser() {
        userRepository.deleteAll().block();

        sampleUser = new UserEntity(
                "Ada",
                "Lovelace",
                "12345678901",
                Instant.now().truncatedTo(ChronoUnit.MILLIS),
                "hash",
                "+905551234567"
        );
        userRepository.save(sampleUser).block();
    }

    @Test
    void getUserByTcKimlikReturnsMatchingUserAsJson() {
        webTestClient.get()
                .uri("/user/{tcKimlik}", sampleUser.getTcKimlik())
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
                .expectBody(UserEntity.class)
                .isEqualTo(sampleUser);
    }
}