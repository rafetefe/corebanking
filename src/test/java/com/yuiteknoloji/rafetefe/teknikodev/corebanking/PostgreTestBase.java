package com.yuiteknoloji.rafetefe.teknikodev.corebanking;

import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.time.Duration;

public abstract class PostgreTestBase {

    @ServiceConnection
    static final PostgreSQLContainer database =
            new PostgreSQLContainer("postgres:19-trixie").withStartupTimeout(Duration.ofSeconds(20));
    static {
        database.start();
    }
}
