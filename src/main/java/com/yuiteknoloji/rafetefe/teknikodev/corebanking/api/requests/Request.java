package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.requests;

import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

import java.util.Objects;
import java.util.UUID;

public abstract class Request {
    @Id
    @UuidGenerator(style= UuidGenerator.Style.VERSION_7)
    protected UUID id;

    @Version
    protected int version;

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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Request request = (Request) o;
        return version == request.version && Objects.equals(id, request.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, version);
    }
}
