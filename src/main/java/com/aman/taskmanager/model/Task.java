package com.aman.taskmanager.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
public class Task extends BaseEntity {

    private String title;
    private boolean completed;
    private Priority priority;
    private final Set<Tag> tags = new LinkedHashSet<>();

    public Task(Long id, String title) {
        this(id, title, Priority.MEDIUM);
    }

    public Task(Long id, String title, Priority priority) {
        super(id);
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (title.length() > 200) {
            throw new IllegalArgumentException("title too long (max 200 chars)");
        }
        this.title = title;
        this.completed = false;
        this.priority = (priority == null) ? Priority.MEDIUM : priority;
    }

    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public Priority getPriority() { return priority; }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (title.length() > 200) {
            throw new IllegalArgumentException("title too long (max 200 chars)");
        }
        this.title = title;
    }

    public void setPriority(Priority priority) {
        this.priority = (priority == null) ? Priority.MEDIUM : priority;
    }

    public void markCompleted() {
        this.completed = true;
    }

    // --- Tag management (COMPOSITION) ---

    public void addTag(Tag tag) {
        if (tag == null) throw new IllegalArgumentException("tag must not be null");
        tags.add(tag);      // Set handles deduplication automatically — returns false if duplicate
    }

    public void removeTag(Tag tag) {
        tags.remove(tag);
    }

    public boolean hasTag(String tagName) {
        return tags.stream().anyMatch(t -> t.getName().equalsIgnoreCase(tagName));
    }

    /**
     * Returns an unmodifiable view — external code cannot mutate internals.
     */
    public Set<Tag> getTags() {
        return Collections.unmodifiableSet(tags);
    }

    @Override
    public String toString() {
        return "Task{id=" + getId()
                + ", title='" + title + '\''
                + ", priority=" + priority
                + ", completed=" + completed
                + ", tags=" + tags
                + ", createdAt=" + getCreatedAt()
                + '}';
    }
}