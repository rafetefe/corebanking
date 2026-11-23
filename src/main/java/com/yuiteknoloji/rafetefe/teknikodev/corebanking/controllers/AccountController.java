package com.yuiteknoloji.rafetefe.teknikodev.corebanking.controllers;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.services.AccountServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value="/account")
public class AccountController {
    private final AccountServiceImpl accountService;

    @Autowired
    AccountController(AccountServiceImpl accountService){
        this.accountService = accountService;
    }


}
