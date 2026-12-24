package com.aman.taskmanager.model;

import com.aman.taskmanager.exception.ValidationException;
import java.util.Set;

public record TaskSummary(
        Long id,
        String title,
        Priority priority,
        boolean completed,
        Set<Tag> tags
) implements Identifiable {

    // Compact constructor: validate & normalize without assigning fields manually
    public TaskSummary {
        if (id == null) {
            throw new ValidationException("id", "must not be null");
        }
        if (title == null || title.isBlank()) {
            throw new ValidationException("title", "must not be blank");
        }
        if (priority == null) {
            priority = Priority.MEDIUM;
        }
        if (tags == null) {
            tags = Set.of();
        }
    }

    public static TaskSummary from(Task task) {
        return new TaskSummary(
                task.getId(),
                task.getTitle(),
                task.getPriority(),
                task.isCompleted(),
                task.getTags()
        );
    }

    @Override
    public Long getId() {
        return id; // Bridges Identifiable's getId() with the record's id()
    }
}
