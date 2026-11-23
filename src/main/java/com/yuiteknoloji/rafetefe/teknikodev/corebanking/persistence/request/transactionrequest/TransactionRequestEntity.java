package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.request.transactionrequest;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.requests.UserRequest;
import org.springframework.data.relational.core.mapping.Table;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Immutable
@Table(name="transaction_requests")
public class TransactionRequestEntity extends UserRequest {

    private UUID sourceAccountId;
    private UUID targetAccountId;
    private String targetIBAN;
    private BigDecimal fundTransferAmount;
    private BigDecimal agreedFee;

    public TransactionRequestEntity(UUID userId, Instant creationDate, UUID accountId, UUID targetAccountId, String targetIBAN, BigDecimal fundTransferAmount, BigDecimal agreedFee) {
        super(userId, creationDate);
        this.sourceAccountId = accountId;
        this.targetAccountId = targetAccountId;
        this.targetIBAN = targetIBAN;
        this.fundTransferAmount = fundTransferAmount;
        this.agreedFee = agreedFee;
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

    public void setTargetAccountId(UUID targetAccountId) {
        this.targetAccountId = targetAccountId;
    }

    public String getTargetIBAN() {
        return targetIBAN;
    }

    public void setTargetIBAN(String targetIBAN) {
        this.targetIBAN = targetIBAN;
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

    @Override
    public String toString() {
        return "TransactionRequestEntity{" +
                "sourceAccountId=" + sourceAccountId +
                ", targetAccountId=" + targetAccountId +
                ", targetIBAN='" + targetIBAN + '\'' +
                ", fundTransferAmount=" + fundTransferAmount +
                ", agreedFee=" + agreedFee +
                ", userId=" + userId +
                ", creationDate=" + creationDate +
                ", id=" + id +
                ", version=" + version +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TransactionRequestEntity that = (TransactionRequestEntity) o;
        return Objects.equals(sourceAccountId, that.sourceAccountId) && Objects.equals(targetAccountId, that.targetAccountId) && Objects.equals(targetIBAN, that.targetIBAN) && Objects.equals(fundTransferAmount, that.fundTransferAmount) && Objects.equals(agreedFee, that.agreedFee);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), sourceAccountId, targetAccountId, targetIBAN, fundTransferAmount, agreedFee);
    }
}
