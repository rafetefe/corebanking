package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.process;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.submodel.ProcessStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/*
		NoSQL, Serializable

		Process
			:TransactionId
			:Reason
			:Status: (Pending/Completed/Failed/Declined)
			:Time
			:Version //TODO:
			:AttemptAmount
 */

//TODO:Convert to mongodb/nosql
@Entity
@Table(name="processes")
public class ProcessEntity {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID id;

    @Version
    private int version;

    private UUID transactionId;
    private String message;
    private ProcessStatus processStatus;
    private Instant creationTime;

    public ProcessEntity() {
    }

    public ProcessEntity(UUID transactionId, String message, ProcessStatus processStatus, Instant creationTime) {
        this.transactionId = transactionId;
        this.message = message;
        this.processStatus = processStatus;
        this.creationTime = creationTime;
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

    public UUID getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(UUID transactionId) {
        this.transactionId = transactionId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ProcessStatus getProcessStatus() {
        return processStatus;
    }

    public void setProcessStatus(ProcessStatus processStatus) {
        this.processStatus = processStatus;
    }

    public Instant getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(Instant creationTime) {
        this.creationTime = creationTime;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProcessEntity that = (ProcessEntity) o;
        return version == that.version && Objects.equals(id, that.id) && Objects.equals(transactionId, that.transactionId) && Objects.equals(message, that.message) && processStatus == that.processStatus && Objects.equals(creationTime, that.creationTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, version, transactionId, message, processStatus, creationTime);
    }

    @Override
    public String toString() {
        return "ProcessEntity{" +
                "id=" + id +
                ", version=" + version +
                ", transactionId=" + transactionId +
                ", message='" + message + '\'' +
                ", processStatus=" + processStatus +
                ", creationTime=" + creationTime +
                '}';
    }

}
