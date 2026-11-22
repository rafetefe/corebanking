package com.yuiteknoloji.rafetefe.teknikodev.corebanking.services;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.dto.User;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.exceptions.NotFoundException;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.submodel.TCKimlik;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.services.mappers.UserMapper;
import org.apache.commons.lang3.NotImplementedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import static java.util.logging.Level.FINE;

@Service
public class UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;

    @Autowired
    public  UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public Mono<UserEntity> getUserByTcKimlik(TCKimlik tcKimlik){
        LOG.info("Fetching User with TcKimlik:{}", tcKimlik);
        return userRepository.getUserEntityByTcKimlik(tcKimlik.toString())
                .switchIfEmpty(Mono.error(new NotFoundException("No user found for TcKimlik:" + tcKimlik)))
                .log(LOG.getName(), FINE);
    }

    public Mono<Void> deleteUser(TCKimlik tcKimlik){
        LOG.debug("Searching User for deletion using TcKimlik :{}", tcKimlik);

        return userRepository.getUserEntityByTcKimlik(tcKimlik.toString())
                .switchIfEmpty(Mono.error( new NotFoundException("User is requested for deletion but not found with TcKimlik" + tcKimlik)))
                .flatMap(userRepository::delete);
    }

    public Mono<Void> updateUser(User dto){
        throw new NotImplementedException();
    }
}
