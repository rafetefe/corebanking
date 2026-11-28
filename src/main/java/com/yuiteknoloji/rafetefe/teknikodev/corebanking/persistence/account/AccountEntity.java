package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.account.AccountStatus;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.account.Currency;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

@Table(name="accounts")
public class AccountEntity {

    /*
    Belki balance varlığını, money varlığını wrapleyen bir abstraction ile ayrıştırabiliriz.
    private class Balance{
        private Money amount;
    }
     */

    @Id
    @UuidGenerator(style = UuidGenerator.Style.RANDOM)//UUID4
    private UUID id;

    @Version
    private int version;

    private Currency currency;

    /*
        money during save
        big decimal during db
        money during read
     */
    private BigDecimal balance;


    private AccountStatus accountStatus;

    public AccountEntity() {
    }

    public AccountEntity(Currency currency,
                         Money balance,
                         AccountStatus accountStatus) {
        this.currency = currency;
        this.balance = balance.bigDecimalValue();
        this.accountStatus = accountStatus;
    }

    public Money getBalance() {
        return Money.of(balance);
    }

    public void setBalance(Money money) {
        this.balance = money.bigDecimalValue();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public AccountStatus getStatus() {
        return accountStatus;
    }

    public void setStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AccountEntity that = (AccountEntity) o;
        return version == that.version && Objects.equals(id, that.id) && Objects.equals(currency, that.currency) && Objects.equals(balance, that.balance) && accountStatus == that.accountStatus;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, version, currency, balance, accountStatus);
    }

    @Override
    public String toString() {
        return "AccountEntity{" +
                "id=" + id +
                ", version=" + version +
                ", currency=" + currency +
                ", balance=" + balance +
                ", status=" + accountStatus +
                '}';
    }
}
