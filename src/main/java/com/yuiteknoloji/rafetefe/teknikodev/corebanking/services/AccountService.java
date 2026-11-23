package com.yuiteknoloji.rafetefe.teknikodev.corebanking.services;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

}
