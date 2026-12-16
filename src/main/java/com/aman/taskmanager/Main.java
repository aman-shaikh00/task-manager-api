package com.aman.taskmanager;

import com.aman.taskmanager.model.Priority;
import com.aman.taskmanager.model.Task;
import com.aman.taskmanager.notification.ConsoleNotifier;
import com.aman.taskmanager.notification.EmailNotifierStub;
import com.aman.taskmanager.notification.LoggingNotifier;
import com.aman.taskmanager.notification.Notifier;
import com.aman.taskmanager.util.TaskFormatter;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task Manager API ===");
        System.out.println("Welcome, Aman! Ready to learn.\n");

        Task t1 = new Task(1L, "Install JDK and Maven");
        Task t2 = new Task(2L, "Set up Git and GitHub");
        Task t3 = new Task(3L, "Create first Maven project", Priority.HIGH);

        t1.markCompleted();
        t2.markCompleted();

        System.out.println("Today's tasks:");
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);

        long completed = List.of(t1, t2, t3).stream()
                .filter(Task::isCompleted)
                .count();

        System.out.printf("%nProgress: %d of 3 tasks completed.%n", completed);
        System.out.println("t1 created at: " + t1.getCreatedAt());

        // --- Overloading demo ---
        TaskFormatter fmt = new TaskFormatter();
        System.out.println("\n--- Overloading demo ---");
        System.out.println(fmt.format(t1));
        System.out.println(fmt.format(t1, true));
        System.out.println(fmt.format(">>", t1));
        System.out.println(fmt.format(">>", t1, true));

        // --- Reference vs object demo ---
        System.out.println("\n--- Reference vs object ---");
        Notifier singleNotifier = new LoggingNotifier();
        singleNotifier.notifyTaskCompleted(t3);

        System.out.println("\n--- Default method demo ---");
        List<Notifier> notifiers = List.of(
                Notifier.console(),
                Notifier.logging(),
                new EmailNotifierStub()
        );

        for (Notifier notifier : notifiers) {
            notifier.notifyTaskCreated(t3);
        }

    }
}
