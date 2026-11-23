package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.request.accountrequest;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.requests.UserRequest;
import org.springframework.data.relational.core.mapping.Table;
import org.hibernate.annotations.Immutable;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Immutable
@Table(name="account_requests")
public class AccountRequestEntity extends UserRequest {

    private AccountRequestOperation accountRequestOperation;

    public AccountRequestEntity(UUID userId, Instant creationDate) {
        super(userId, creationDate);
    }

    public AccountRequestEntity(UUID userId, Instant creationDate, AccountRequestOperation accountRequestOperation) {
        super(userId, creationDate);
        this.accountRequestOperation = accountRequestOperation;
    }

    public AccountRequestOperation getAccountRequestOperation() {
        return accountRequestOperation;
    }

    public void setAccountRequestOperation(AccountRequestOperation accountRequestOperation) {
        this.accountRequestOperation = accountRequestOperation;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        AccountRequestEntity that = (AccountRequestEntity) o;
        return accountRequestOperation == that.accountRequestOperation;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), accountRequestOperation);
    }

    @Override
    public String toString() {
        return "AccountRequestEntity{" +
                "accountRequestOperation=" + accountRequestOperation +
                ", userId=" + userId +
                ", creationDate=" + creationDate +
                ", id=" + id +
                ", version=" + version +
                '}';
    }
}
