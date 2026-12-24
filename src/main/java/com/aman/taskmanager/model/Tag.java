package com.aman.taskmanager.model;

import com.aman.taskmanager.exception.ValidationException;
import java.util.Objects;

/**
 * A simple label attached to a Task.
 * Immutable value object — no identity beyond its name.
 */
public final class Tag {

    private final String name;

    public Tag(String name) {
        if (name == null || name.isBlank()) {
            throw new ValidationException("tag name", "must not be blank");
        }
        if (name.length() > 30) {
            throw new ValidationException("tag name", "too long (max 30 chars)");
        }
        this.name = name.trim().toLowerCase();
    }

    public String getName() { return name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tag)) return false;
        Tag tag = (Tag) o;
        return Objects.equals(name, tag.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "#" + name;
    }
}
