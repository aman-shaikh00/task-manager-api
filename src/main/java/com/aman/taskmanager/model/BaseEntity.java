package com.aman.taskmanager.model;

import com.aman.taskmanager.exception.ValidationException;
import java.time.Instant;
import java.util.Objects;

public abstract class BaseEntity implements Identifiable {

    private final Long id;
    private final Instant createdAt;

    protected BaseEntity(Long id) {
        if (id == null) throw new ValidationException("id", "must not be null");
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

    /**
     * Entity equality: two BaseEntities are equal if they have the same ID.
     * Subclasses must NOT override this — breaking symmetry breaks HashMap.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                          // reflexive + fast path
        if (!(o instanceof BaseEntity)) return false;       // null-safe + type-safe
        BaseEntity that = (BaseEntity) o;
        return Objects.equals(id, that.id);                  // id-based
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);                             // must match equals
    }
}
