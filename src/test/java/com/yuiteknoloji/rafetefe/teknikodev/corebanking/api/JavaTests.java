package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.PhoneNumber;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.TcKimlik;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JavaTests {
    //For proving my assumptions about certain runtime behaviors
    UserRepository userRepository;



    public void inheritanceBehaviorsOfRequstFamily(){
        UserEntity user = new UserEntity("Ada", "Lovelace", TcKimlik.of("12345678901"), Instant.now(), "hash", PhoneNumber.of("+905551234567"));
        user.setId(UUID.randomUUID());
        userRepository.save(user).block();

        assertEquals(1, userRepository.findAll().collectList().block().size());
    }
}
