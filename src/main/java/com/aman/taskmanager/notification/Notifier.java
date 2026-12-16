package com.aman.taskmanager.notification;

import com.aman.taskmanager.model.Task;

public interface Notifier {

    void notifyTaskCompleted(Task task);

    String getName();

    /**
     * Default method: subclasses can override for custom behavior.
     */
    default void notifyTaskCreated(Task task) {
        System.out.println("[" + getName() + "] Task created: " + task.getTitle());
    }

    /**
     * Default method: only notify if the task is not already completed.
     * Sensible default; implementations may override.
     */
    default boolean shouldNotify(Task task) {
        return task != null && !task.isCompleted();
    }

    /**
     * Static factory method — convenient construction.
     * Usage: Notifier.console()
     */
    static Notifier console() {
        return new ConsoleNotifier();
    }

    static Notifier logging() {
        return new LoggingNotifier();
    }
}