package com.aman.taskmanager.model;

import java.time.Instant;

public abstract class BaseEntity implements Identifiable {

    private final Long id;
    private final Instant createdAt;

    protected BaseEntity(Long id) {
        if (id == null) throw new IllegalArgumentException("id must not be null");
        this.id = id;
        this.createdAt = Instant.now();
    }

    @Override
    public final Long getId() {
        return id;
    }

    public final Instant getCreatedAt() {
        return createdAt;
    }
}