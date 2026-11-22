package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.requests;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public abstract class UserRequest extends Request{
    protected UUID userId;
    protected Instant creationDate;

    public UserRequest(UUID userId, Instant creationDate) {
        this.userId = userId;
        this.creationDate = creationDate;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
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
        if (!super.equals(o)) return false;
        UserRequest that = (UserRequest) o;
        return Objects.equals(userId, that.userId) && Objects.equals(creationDate, that.creationDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), userId, creationDate);
    }
}
