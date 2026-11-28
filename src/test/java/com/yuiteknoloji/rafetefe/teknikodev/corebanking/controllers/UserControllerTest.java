package com.yuiteknoloji.rafetefe.teknikodev.corebanking.controllers;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.PostgreTestBase;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;


public class UserControllerTest extends PostgreTestBase {

    private UserRepository userRepository;

    private UserEntity sampleUser;

    @BeforeEach
    void createSampleUser() {
        userRepository.deleteAll().block();
    }

}