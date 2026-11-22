package com.yuiteknoloji.rafetefe.teknikodev.corebanking.model;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.model.submodel.AccountStatus;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.model.submodel.Currency;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

/*
		Account(Hesap)
			:AccountID(UUIDv4) //Account, ortak hesap veya openbanking nedeniyle paylaşılabilen bir resource. Fakat kullanıcının hesabının hangi tarihte açıldığının paylaştığı bir rıza olmayabilir.
			:Currency
			:Bakiye(Money)
			:Status:(Aktif/Pasif)
 */

@Entity
@Table(name="accounts")
public class AccountEntity {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.RANDOM)//UUID4
    private UUID id;

    @Version
    private int version;

    private Currency currency;
    private BigDecimal balance;
    private AccountStatus accountStatus;

    public AccountEntity() {
    }

    public AccountEntity(UUID id, Currency currency, BigDecimal balance, AccountStatus accountStatus) {
        this.id = id;
        this.currency = currency;
        this.balance = balance;
        this.accountStatus = accountStatus;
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

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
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
