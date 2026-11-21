package com.yuiteknoloji.rafetefe.teknikodev.corebanking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerSample {

    public ControllerSample(){
        
    }

    @GetMapping(value = "/deneme", produces = "application/json")
    public Integer getDeneme(){
        return 202;
    }
}
