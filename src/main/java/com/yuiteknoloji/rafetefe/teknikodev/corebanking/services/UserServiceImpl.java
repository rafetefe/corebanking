package com.yuiteknoloji.rafetefe.teknikodev.corebanking.services;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.dto.User;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.exceptions.NotFoundException;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.PhoneNumber;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.TcKimlik;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.UserService;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import org.apache.commons.lang3.NotImplementedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.net.http.HttpHeaders;
import java.util.UUID;

import static java.util.logging.Level.FINE;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public Mono<UserEntity> getUser(HttpHeaders headers, UUID userId) {
        String parameterName="userId";

        LOG.info("Fetching User with {}:{}", parameterName, userId);

        return userRepository
                .findById(userId)
                .switchIfEmpty(Mono.error(new NotFoundException("No user found for {}:{}:", parameterName, userId)))
                .log(LOG.getName(), FINE);
    }

    @Override
    public Mono<UserEntity> getUser(HttpHeaders headers, TcKimlik tcKimlik) {
        String parameterName="tcKimlik";

        LOG.info("Fetching User with {}:{}", parameterName, tcKimlik);

        return userRepository
                .findByTcKimlik(tcKimlik.toString())
                .switchIfEmpty(Mono.error(new NotFoundException("No user found for {}:{}:", parameterName, tcKimlik)))
                .log(LOG.getName(), FINE);
    }

    @Override
    public Mono<UserEntity> getUser(HttpHeaders headers, PhoneNumber phoneNumber) {
        String parameterName="phoneNumber";

        LOG.info("Fetching User with {}:{}", parameterName, phoneNumber);

        return userRepository
                    .findByPhoneNumber(phoneNumber.toString())
                .switchIfEmpty(Mono.error(new NotFoundException("No user found for {}:{}:", parameterName, phoneNumber)))
                .log(LOG.getName(), FINE);
    }
}
