package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JavaTests {
    //For proving my assumptions about certain runtime behaviors

    @Test
    public inheritanceBehaviorsOfRequstFamily(){
         user = new UserEntity("Ada", "Lovelace", "12345678901", Instant.now(), "hash", "+905551234567");
        user.setId(UUID.randomUUID());
        userRepository.save(user).block();

        assertEquals(1, userRepository.findAll().collectList().block().size());
    }
}
