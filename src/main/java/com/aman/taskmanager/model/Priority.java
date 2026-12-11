package com.aman.taskmanager.model;

/**
 * Task priority levels, ordered from lowest to highest urgency.
 * Used by Task to determine scheduling and display order.
 */
public enum Priority {

    LOW,
    MEDIUM,
    HIGH;

    /**
     * Returns true if this priority is HIGH.
     */
    public boolean isHigh() {
        return this == HIGH;
    }
}