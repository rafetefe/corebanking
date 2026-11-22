package com.yuiteknoloji.rafetefe.teknikodev.corebanking;

import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = RANDOM_PORT)
public class UserServiceTests extends PostgreTestBase {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setupDb(){
        userRepository.deleteAll();
    }

    @Test
    void getUser(){
        assertEquals(0, userRepository.findAll().collectList().block().size());
    }
}
