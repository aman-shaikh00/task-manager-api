package com.aman.taskmanager;

import com.aman.taskmanager.model.*;
import com.aman.taskmanager.notification.ConsoleNotifier;
import com.aman.taskmanager.notification.EmailNotifierStub;
import com.aman.taskmanager.notification.LoggingNotifier;
import com.aman.taskmanager.notification.Notifier;
import com.aman.taskmanager.util.TaskFormatter;

import java.util.Set;


import java.util.*;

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



        // --- Composition demo ---
        System.out.println();
        System.out.println("--- Composition: Task has-a List<Tag> ---");

        Task tagDemo = new Task(99L, "Prepare standup notes", Priority.HIGH);
        tagDemo.addTag(new Tag("meeting"));
        tagDemo.addTag(new Tag("MEETING"));   // ← same normalized name — duplicate ignored
        tagDemo.addTag(new Tag("urgent"));

        System.out.println("Task: " + tagDemo.getTitle());
        System.out.println("Tags: " + tagDemo.getTags());
        System.out.println("Has 'meeting'? " + tagDemo.hasTag("meeting"));
        System.out.println("Has 'urgent'?  " + tagDemo.hasTag("URGENT"));

// Try mutating the returned list — should be blocked by unmodifiableList
        try {
            tagDemo.getTags().add(new Tag("hack"));
            System.out.println("PROBLEM: list was mutable!");
        } catch (UnsupportedOperationException e) {
            System.out.println("Encapsulation works: cannot mutate getTags() directly");
        }

// Proper removal — use the API
        tagDemo.removeTag(new Tag("urgent"));
        System.out.println("After remove: " + tagDemo.getTags());


        // Why inheritance could not solve this:
// - If TaggedTask extended Task, we'd have to duplicate tag logic for every subclass
// - RecurringTaggedTask extends TaggedTask — for combined features
// - Adding "attachments" would mean adding yet another dimension
// - With 4 features → up to 15 subclasses
// - With composition: Task has-a List<Tag> AND has-a RecurrenceRule AND has-a List<Attachment>
//   → always ONE Task class, flexible field additions




        System.out.println();
        System.out.println("--- BUG DEMO: Task equality is broken ---");

        Task a = new Task(1L, "Buy milk");
        Task b = new Task(1L, "Buy milk");   // same id, same title

        System.out.println("a.equals(b): " + a.equals(b));       // expected: true → we'll see false
        System.out.println("a.hashCode() == b.hashCode(): " + (a.hashCode() == b.hashCode()));

        Set<Task> taskSet = new HashSet<>();
        taskSet.add(a);
        taskSet.add(b);
        System.out.println("HashSet size after adding 2 'equal' tasks: " + taskSet.size());

        Map<Task, String> taskMap = new HashMap<>();
        taskMap.put(a, "my-value");
        System.out.println("taskMap.get(b) [should return 'my-value']: " + taskMap.get(b));






        System.out.println();
        System.out.println("--- Entity vs Value Object equality ---");

// Value object equality — Tag (already implemented)
        Tag tagA = new Tag("meeting");
        Tag tagB = new Tag("meeting");
        Tag tagC = new Tag("urgent");

        System.out.println("Tag equality (value object):");
        System.out.println("  tagA.equals(tagB): " + tagA.equals(tagB));   // true — same name
        System.out.println("  tagA.equals(tagC): " + tagA.equals(tagC));   // false — different name

// Entity equality — Task (id-based)
        Task task1 = new Task(1L, "Buy milk");
        Task task2 = new Task(1L, "Buy eggs");      // same id, different title
        Task task3 = new Task(2L, "Buy milk");      // different id, same title

        System.out.println("Task equality (entity):");
        System.out.println("  task1.equals(task2): " + task1.equals(task2));   // true — same id
        System.out.println("  task1.equals(task3): " + task1.equals(task3));   // false — different id

// The insight:
// Same ID, different title → SAME entity (Task)
// Same title, different ID → DIFFERENT entity (Task)
// Same name, both Tag → SAME value object

        // Rule: Entity equality → id-based. Value object equality → content-based.
// Task with id=1, title="x" == Task with id=1, title="y"  (same entity)
// Task with id=1, title="x" != Task with id=2, title="x"  (different entities)
// Tag("meeting") == Tag("meeting")                        (same value)


        System.out.println();
        System.out.println("--- toString demo ---");
        System.out.println("Task: " + t1);              // invokes toString
        System.out.println("Tag: " + new Tag("meeting"));
        System.out.println("Priority: " + Priority.HIGH);   // enum has built-in toString





        System.out.println();
        System.out.println("--- Benchmark: List vs Set lookup on 10,000 tags ---");

        List<Tag> tagList = new ArrayList<>();
        Set<Tag> tagSet = new HashSet<>();
        for (int i = 0; i < 10_000; i++) {
            Tag t = new Tag("tag-" + i);
            tagList.add(t);
            tagSet.add(t);
        }

        Tag target = new Tag("tag-9999");

        long start = System.nanoTime();
        boolean foundInList = tagList.contains(target);
        long end = System.nanoTime();
        System.out.printf("List.contains:  %6.3f ms  (found=%b)%n",
                (end - start) / 1_000_000.0, foundInList);

        start = System.nanoTime();
        boolean foundInSet = tagSet.contains(target);
        end = System.nanoTime();
        System.out.printf("Set.contains:   %6.3f ms  (found=%b)%n",
                (end - start) / 1_000_000.0, foundInSet);



        System.out.println("\n--- 1. Accessors & Content Equality ---");
        TaskSummary s1 = TaskSummary.from(t1);
        TaskSummary s2 = TaskSummary.from(t1);
        System.out.println("toString(): " + s1);
        System.out.println("Accessors: " + s1.id() + " | " + s1.title() + " | " + s1.priority());
        System.out.println("Content equals: " + s1.equals(s2));

        System.out.println("\n--- 2. Compact Constructor Validation ---");
        try {
            new TaskSummary(null, "Test", Priority.HIGH, false, Set.of());
        } catch (IllegalArgumentException e) {
            System.out.println("Caught null id: " + e.getMessage());
        }
        TaskSummary normalized = new TaskSummary(99L, "Normalized", null, false, null);
        System.out.println("Defaults applied: " + normalized.priority() + ", " + normalized.tags());

        System.out.println("\n--- 3. Collections (HashSet & HashMap) ---");
        Set<TaskSummary> set = new HashSet<>();
        set.add(new TaskSummary(1L, "Buy milk", Priority.HIGH, false, Set.of()));
        set.add(new TaskSummary(1L, "Buy milk", Priority.HIGH, false, Set.of()));
        System.out.println("Set size (expected 1): " + set.size());

        System.out.println("\n--- 4. Interface Polymorphism ---");
        Identifiable ident = s1;
        System.out.println("Via interface getId(): " + ident.getId());


    }
}
