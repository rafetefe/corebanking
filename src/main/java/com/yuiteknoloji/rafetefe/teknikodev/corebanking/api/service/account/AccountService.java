package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.account;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account.AccountEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.http.HttpHeaders;
import java.util.List;
import java.util.UUID;

public interface AccountService {

    /**
     * Sample usage: "curl $HOST:$PORT/account?accountId=UUID".
     *
     * @param accountId internal UUID of account
     * @return Account{Balance,Currency,AccountStatus}
     */
    @GetMapping(value = "/account", produces = "application/json")
    Mono<AccountEntity> getAccount(
            @RequestHeader HttpHeaders headers,
            @RequestParam(value = "accountId", required = true) UUID accountId
            );

    /**
     * Sample usage: "curl -d '[accountId,accountId...]' -X QUERY $HOST:$PORT/accounts".
     *
     * @apiNote RFC 10008, QUERY, Behaves like get but accepts requestBody.
     * @return Account[]
     */
    @RequestMapping(
            method = RequestMethod.QUERY,
            value = "/accounts",
            produces = "application/json",
            consumes = "application/json")
    Flux<AccountEntity> getAccounts(@RequestHeader HttpHeaders headers, @RequestBody(required = true) List<UUID> body);
}
