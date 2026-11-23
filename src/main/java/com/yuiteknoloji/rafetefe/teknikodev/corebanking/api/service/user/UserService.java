package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Mono;

import java.net.http.HttpHeaders;
import java.util.UUID;

public interface UserService {

    //TODO:implement input validators

    /**
     * Sample usage: "curl $HOST:$PORT/user?userId=userUUID".
     *
     * @param userId internal UUID of user
     * @return UserEntity{firstName,lastName,tcKimlik,phoneNumber,password,creationDate}
     */
    @GetMapping(value="/user", produces = "application/json")
    public Mono<UserEntity> getUser(
            @RequestHeader HttpHeaders headers,
            @RequestParam(value = "userId") UUID userId
            );

    /**
     * Sample usage: "curl $HOST:$PORT/user?tcKimlik=tcKimlik".
     *
     * @param tcKimlik
     * @return UserEntity{firstName,lastName,tcKimlik,phoneNumber,password,creationDate}
     */
    @GetMapping(value="/user", produces = "application/json")
    public Mono<UserEntity> getUser(
            @RequestHeader HttpHeaders headers,
            @RequestParam(value="tcKimlik") TcKimlik tcKimlik
    );

    /**
     * Sample usage: "curl $HOST:$PORT/user?phoneNumber=phoneNumber".
     *
     * @param phoneNumber
     * @return UserEntity{firstName,lastName,tcKimlik,phoneNumber,password,creationDate}
     */
    @GetMapping(value="/user", produces = "application/json")
    public Mono<UserEntity> getUser(
            @RequestHeader HttpHeaders headers,
            @RequestParam(value = "phoneNumber") PhoneNumber phoneNumber
    );
}
