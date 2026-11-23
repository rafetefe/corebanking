package com.yuiteknoloji.rafetefe.teknikodev.corebanking.services;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.exceptions.NotFoundException;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.account.Account;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.account.AccountService;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account.AccountEntity;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account.AccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.http.HttpHeaders;
import java.util.List;
import java.util.UUID;

import static java.util.logging.Level.FINE;

@Service
public class AccountServiceImpl implements AccountService {

    private static final Logger LOG = LoggerFactory.getLogger(AccountServiceImpl.class);

    private final AccountRepository accountRepository;

    @Autowired
    public AccountServiceImpl(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    @Override
    public Mono<AccountEntity> getAccount(HttpHeaders headers, UUID accountId) {
        return accountRepository
                .findById(accountId)
                .switchIfEmpty(Mono.error(new NotFoundException("No account found for given uuid: {}", accountId.toString())))
                .log(LOG.getName(), FINE);
    }

    @Override
    public Flux<AccountEntity> getAccounts(HttpHeaders headers, List<UUID> body) {
        return Flux.fromIterable(body)
                .flatMap(uuid -> accountRepository
                        .findById(uuid)
                        .switchIfEmpty(Mono.error(new NotFoundException("No account found for given uuid: {}", uuid.toString())))
                );
    }
}
