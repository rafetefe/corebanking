package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.transactionrequest;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/*
			:RequestID(UUIDv7)
			:UserID
			:AccountID
			:TargetAccountID(IBAN)
			:FundTransferAmount(Money)
			:AggreedFee(Money)
			:CreationDate
			:TransferType:(Havale/SelfHavale/FAST/SWIFT...)
			:İşlemTipi:(NakitÇıkış/NakitGiriş/Transfer/Payment...)
 */

@Entity
@Immutable
@Table(name="transaction_requests")
public class TransactionRequestEntity {
    @Id
    @UuidGenerator(style= UuidGenerator.Style.VERSION_7)
    private UUID id;

    @Version
    private int version;

    private UUID userId;
    private UUID accountId;
    private UUID targetAccountId;
    private BigDecimal fundTransferAmount;
    private BigDecimal agreedFee;
    private Instant creationDate;

    public TransactionRequestEntity() {
    }

    public TransactionRequestEntity(UUID accountId, UUID userId, UUID targetAccountId, Instant creationDate, BigDecimal agreedFee, BigDecimal fundTransferAmount) {
        this.accountId = accountId;
        this.userId = userId;
        this.targetAccountId = targetAccountId;
        this.creationDate = creationDate;
        this.agreedFee = agreedFee;
        this.fundTransferAmount = fundTransferAmount;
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

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public UUID getAccountId() {
        return accountId;
    }

    public void setAccountId(UUID accountId) {
        this.accountId = accountId;
    }

    public UUID getTargetAccountId() {
        return targetAccountId;
    }

    public void setTargetAccountId(UUID targetAccountId) {
        this.targetAccountId = targetAccountId;
    }

    public BigDecimal getFundTransferAmount() {
        return fundTransferAmount;
    }

    public void setFundTransferAmount(BigDecimal fundTransferAmount) {
        this.fundTransferAmount = fundTransferAmount;
    }

    public BigDecimal getAgreedFee() {
        return agreedFee;
    }

    public void setAgreedFee(BigDecimal agreedFee) {
        this.agreedFee = agreedFee;
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Instant creationDate) {
        this.creationDate = creationDate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TransactionRequestEntity that = (TransactionRequestEntity) o;
        return version == that.version && Objects.equals(id, that.id) && Objects.equals(userId, that.userId) && Objects.equals(accountId, that.accountId) && Objects.equals(targetAccountId, that.targetAccountId) && Objects.equals(fundTransferAmount, that.fundTransferAmount) && Objects.equals(agreedFee, that.agreedFee) && Objects.equals(creationDate, that.creationDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, version, userId, accountId, targetAccountId, fundTransferAmount, agreedFee, creationDate);
    }
}
