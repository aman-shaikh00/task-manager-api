package com.aman.taskmanager.model;

/**
 * Represents a single task in the task manager.
 * This is a simple starting point — Phase 1 will expand it.
 */
public class Task {

    private Long id;
    private String title;
    private boolean completed;

    public Task(Long id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', completed=" + completed + "}";
    }
}