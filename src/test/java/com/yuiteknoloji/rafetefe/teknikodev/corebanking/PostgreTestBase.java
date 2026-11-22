package com.yuiteknoloji.rafetefe.teknikodev.corebanking;

import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.time.Duration;

public abstract class PostgreTestBase {

    @ServiceConnection
    static final PostgreSQLContainer database =
            new PostgreSQLContainer("postgres:19-trixie").withStartupTimeout(Duration.ofSeconds(20));
    static {
        database.start();
    }

    @DynamicPropertySource
    static void liquibaseProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.liquibase.url", database::getJdbcUrl);
        registry.add("spring.liquibase.user", database::getUsername);
        registry.add("spring.liquibase.password", database::getPassword);
    }
}
