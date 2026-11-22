package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.useraccountrelation;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/*
		UserAccountRelation:
			InternalAccountID: UUIDv7
			MüşteriID
			AccountID
			CreationDate (UUIDv7 içinde creationTime barındırıyor zaten, ama yarın veri analizi için hesap oluşturma tarihleri gerekince, bu dönüştürme farklı bir tabloda tutulması ve sıklıkla düzenleme gereksinimi oluşturucak. computation maliyeti adına creationDate tutmak daha ucuz.)
			TODO:DTO
			İşlemGeçmişi (ComputationID?*)
			IBAN
			RızaID
 */

@Entity
@Table(name = "user_account_relations")
public class UserAccountRelationEntity {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID id;

    @Version
    private int version;

    private UUID userId;
    private UUID accountId;
    private Instant createDate;
    private String iban;
    private UUID rizaId;

    public UserAccountRelationEntity() {
    }

    public UserAccountRelationEntity(UUID userId, UUID accountId, Instant createDate, String iban, UUID rizaId) {
        this.userId = userId;
        this.accountId = accountId;
        this.createDate = createDate;
        this.iban = iban;
        this.rizaId = rizaId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserAccountRelationEntity that = (UserAccountRelationEntity) o;
        return version == that.version && Objects.equals(id, that.id) && Objects.equals(userId, that.userId) && Objects.equals(accountId, that.accountId) && Objects.equals(createDate, that.createDate) && Objects.equals(iban, that.iban) && Objects.equals(rizaId, that.rizaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, version, userId, accountId, createDate, iban, rizaId);
    }

    @Override
    public String toString() {
        return "UserAccountRelationEntity{" +
                "id=" + id +
                ", version=" + version +
                ", userId=" + userId +
                ", accountId=" + accountId +
                ", createDate=" + createDate +
                ", iban='" + iban + '\'' +
                ", rizaId=" + rizaId +
                '}';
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

    public Instant getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Instant createDate) {
        this.createDate = createDate;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public UUID getRizaId() {
        return rizaId;
    }

    public void setRizaId(UUID rizaId) {
        this.rizaId = rizaId;
    }
}
