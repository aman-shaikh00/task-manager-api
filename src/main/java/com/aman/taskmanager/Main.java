package com.aman.taskmanager;

import com.aman.taskmanager.notification.ConsoleNotifier;
import com.aman.taskmanager.notification.EmailNotifierStub;
import com.aman.taskmanager.notification.LoggingNotifier;
import com.aman.taskmanager.notification.Notifier;
import com.aman.taskmanager.util.TaskFormatter;
import com.aman.taskmanager.model.Priority;
import com.aman.taskmanager.model.Task;

import java.util.List;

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
        TaskFormatter fmt = new TaskFormatter();
        System.out.println("--- Overloading demo ---");
        System.out.println(fmt.format(t1));
        System.out.println(fmt.format(t1, true));
        System.out.println(fmt.format(">>", t1));
        System.out.println(fmt.format(">>", t1, true));

        // --- Polymorphism demo ---
        System.out.println();
        System.out.println("--- Polymorphism demo ---");

        Notifier consoleN = new ConsoleNotifier();
        Notifier loggingN = new LoggingNotifier();

// Same method call, different behavior
        consoleN.notifyTaskCompleted(t1);
        loggingN.notifyTaskCompleted(t1);

// Polymorphic collection — the real power
        List<Notifier> notifiers = List.of(consoleN, loggingN);
        for (Notifier n : notifiers) {
            n.notifyTaskCompleted(t2);
        }

// Show the identity through getName()
        for (Notifier n : notifiers) {
            System.out.println("Notifier: " + n.getName());
        }

        // --- Reference vs object demonstration ---
        System.out.println();
        System.out.println("--- Reference vs object ---");

        Notifier n = new LoggingNotifier();   // reference = Notifier (interface), object = LoggingNotifier
        n.notifyTaskCompleted(t3);            // Which implementation runs? (LoggingNotifier's)

// Try calling a method that ONLY LoggingNotifier has (none here — but suppose)
// n.someLoggingOnlyMethod();  // ← would NOT compile — Notifier doesn't know it

        // Compile-time: compiler sees 'n' as Notifier → only Notifier's methods allowed
// Runtime: JVM sees 'n' as LoggingNotifier → its notifyTaskCompleted runs
// Rule: compile against reference, run against object

        List<Notifier> allNotifiers = List.of(
                new ConsoleNotifier(),
                new LoggingNotifier(),
                new EmailNotifierStub()
        );

        for (Notifier  notifier : allNotifiers) {
            notifier.notifyTaskCompleted(t3);
        }// Added EmailNotifierStub — loop logic didn't change at all.
// That's polymorphism: extension without modification (Open-Closed Principle preview).

    }
}