package com.aman.taskmanager.model;

/**
 * Contract for any entity that has a unique identifier.
 * Implementations must provide a stable, non-null ID.
 */
public interface Identifiable {

    Long getId();

    /**
     * Default description — subclasses can override.
     */
    default String shortDescription() {
        return getClass().getSimpleName() + "[id=" + getId() + "]";
    }
}
