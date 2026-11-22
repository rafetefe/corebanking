package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.transaction;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.resource.transaction.spi.TransactionStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/*
		SQL, ACID, Serializable, Idempotent

		Transaction
			:TransactionRequestID(UUIDv7)
			:SourceAccountID
			:TargetAccountID
			:FundTransferAmount
			:Fee
			:CreationDate
			:CompletionDate
			:~~isCompleted:(Pending/Completed/Failed/Declined)~~ transactionStatus

		//TODO: Transfer Tipi gereklimi tespit et
		//TODO: ACID araştırması
		-
 */

@Entity
@Table(name="transactions")
public class TransactionEntity {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID id;

    @Version
    private int version;

    private UUID sourceAccountId;
    private UUID targetAccountId;
    private BigDecimal fundTransferAmount;
    private BigDecimal fee;
    private Instant creationDate;
    private Instant completionDate;
    private TransactionStatus transactionStatus;

    public TransactionEntity() {
    }

    public TransactionEntity(UUID targetAccountId, UUID sourceAccountId, BigDecimal fundTransferAmount, BigDecimal fee, Instant creationDate, Instant completionDate, TransactionStatus transactionStatus) {
        this.targetAccountId = targetAccountId;
        this.sourceAccountId = sourceAccountId;
        this.fundTransferAmount = fundTransferAmount;
        this.fee = fee;
        this.creationDate = creationDate;
        this.completionDate = completionDate;
        this.transactionStatus = transactionStatus;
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

    public UUID getSourceAccountId() {
        return sourceAccountId;
    }

    public void setSourceAccountId(UUID sourceAccountId) {
        this.sourceAccountId = sourceAccountId;
    }

    public UUID getTargetAccountId() {
        return targetAccountId;
    }

    public void setTargetAccountId(UUID trangetAccountId) {
        this.targetAccountId = trangetAccountId;
    }

    public BigDecimal getFundTransferAmount() {
        return fundTransferAmount;
    }

    public void setFundTransferAmount(BigDecimal fundTransferAmount) {
        this.fundTransferAmount = fundTransferAmount;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Instant creationDate) {
        this.creationDate = creationDate;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public Instant getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(Instant completionDate) {
        this.completionDate = completionDate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TransactionEntity that = (TransactionEntity) o;
        return version == that.version && Objects.equals(id, that.id) && Objects.equals(sourceAccountId, that.sourceAccountId) && Objects.equals(targetAccountId, that.targetAccountId) && Objects.equals(fundTransferAmount, that.fundTransferAmount) && Objects.equals(fee, that.fee) && Objects.equals(creationDate, that.creationDate) && Objects.equals(completionDate, that.completionDate) && transactionStatus == that.transactionStatus;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, version, sourceAccountId, targetAccountId, fundTransferAmount, fee, creationDate, completionDate, transactionStatus);
    }

    @Override
    public String toString() {
        return "TransactionEntity{" +
                "id=" + id +
                ", version=" + version +
                ", sourceAccountId=" + sourceAccountId +
                ", targetAccountId=" + targetAccountId +
                ", fundTransferAmount=" + fundTransferAmount +
                ", fee=" + fee +
                ", creationDate=" + creationDate +
                ", completionDate=" + completionDate +
                ", transactionStatus=" + transactionStatus +
                '}';
    }
}
