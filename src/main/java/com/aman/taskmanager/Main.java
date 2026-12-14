package com.aman.taskmanager;

import com.aman.taskmanager.model.Priority;
import com.aman.taskmanager.model.Task;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task Manager API ===");
        System.out.println("Phase 0 setup complete.");
        System.out.println("Welcome, Aman! Ready to learn.");
        System.out.println();

        Task t1 = new Task(1L, "Install JDK and Maven");
        Task t2 = new Task(2L, "Set up Git and GitHub");
        Task t3 = new Task(3L, "Create first Maven project", Priority.HIGH);

        t1.markCompleted();
        t2.markCompleted();

        System.out.println("Today's tasks:");
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);

        long completed = java.util.List.of(t1, t2, t3).stream()
                .filter(Task::isCompleted)
                .count();

        System.out.println();
        System.out.printf("Progress: %d of 3 tasks completed.%n", completed);
        System.out.println("t1 created at: " + t1.getCreatedAt());
    }
}