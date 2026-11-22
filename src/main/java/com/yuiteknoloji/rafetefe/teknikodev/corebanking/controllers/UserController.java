package com.yuiteknoloji.rafetefe.teknikodev.corebanking.controllers;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.dto.User;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.submodel.TCKimlik;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@Controller
@RequestMapping(value="/user")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping(value="/{tcKimlik}", produces = "application/json")
    @ResponseBody
    public Mono<UserEntity> getUser(@RequestHeader HttpHeaders headers, @PathVariable String tcKimlik){
        return userService.getUserByTcKimlik(new TCKimlik(tcKimlik));
    }
}
