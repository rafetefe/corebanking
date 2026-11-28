package com.yuiteknoloji.rafetefe.teknikodev.corebanking.services;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.PostgreTestBase;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.account.AccountStatus;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.account.Currency;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account.AccountEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account.AccountRepository;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account.Money;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.boot.liquibase.autoconfigure.LiquibaseAutoConfiguration;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.account.Currency;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataR2dbcTest
@ImportAutoConfiguration(LiquibaseAutoConfiguration.class)
public class AccountServiceTests extends PostgreTestBase {

    @Autowired
    private AccountRepository accountRepository;

    @BeforeEach
    void setupDb(){
        accountRepository.deleteAll().block();
    }

    @Test
    void getAccount(){
        assertEquals(0, accountRepository.findAll().collectList().block().size());

        Currency var1 = Currency.TRY;
        Money var2 = Money.of(BigDecimal.valueOf(2_123_452.512));
        AccountStatus var3 = AccountStatus.ACTIVE;

        AccountEntity account = new AccountEntity(var1, var2, var3);
        accountRepository.save(account).block();

        assertEquals(1, accountRepository.findAll().collectList().block().size());

       AccountEntity readAccount = accountRepository.findAll().blockFirst();
       assertEquals(account, readAccount);
    }
}
