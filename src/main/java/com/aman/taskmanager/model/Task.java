package com.aman.taskmanager.model;

public class Task extends BaseEntity {

    private String title;
    private boolean completed;
    private Priority priority;

    public Task(Long id, String title) {
        this(id, title, Priority.MEDIUM);
    }

    public Task(Long id, String title, Priority priority) {
        super(id);   // ← BaseEntity validates id, sets createdAt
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

    @Override
    public String toString() {
        return "Task{id=" + getId()
                + ", title='" + title + '\''
                + ", priority=" + priority
                + ", completed=" + completed
                + ", createdAt=" + getCreatedAt()
                + '}';
    }
}