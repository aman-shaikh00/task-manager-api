package com.aman.taskmanager.model;

/**
 * Represents a single task in the task manager.
 * This is a simple starting point — Phase 1 will expand it.
 */
public class Task {

    private Long id;
    private String title;
    private boolean completed;
    private Priority priority;

    public Task(Long id, String title) {
        this(id, title, Priority.MEDIUM);
    }

    public Task(Long id, String title, Priority priority) {
        this.id = id;
        this.title = title;
        this.completed = false;
        this.priority = (priority == null) ? Priority.MEDIUM : priority;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public Priority getPriority() { return priority; }

    public void setPriority(Priority priority) {
        this.priority = (priority == null) ? Priority.MEDIUM : priority;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        return "Task{id=" + id
                + ", title='" + title + '\''
                + ", priority=" + priority
                + ", completed=" + completed
                + '}';
    }
}
