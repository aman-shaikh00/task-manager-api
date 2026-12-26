package com.aman.taskmanager;

import com.aman.taskmanager.exception.BusinessException;
import com.aman.taskmanager.exception.ResourceNotFoundException;
import com.aman.taskmanager.exception.TaskManagerException;
import com.aman.taskmanager.exception.ValidationException;
import com.aman.taskmanager.model.Identifiable;
import com.aman.taskmanager.model.Pair;
import com.aman.taskmanager.model.Priority;
import com.aman.taskmanager.model.Tag;
import com.aman.taskmanager.model.Task;
import com.aman.taskmanager.model.TaskSummary;
import com.aman.taskmanager.notification.EmailNotifierStub;
import com.aman.taskmanager.notification.LoggingNotifier;
import com.aman.taskmanager.notification.Notifier;
import com.aman.taskmanager.strategy.PriorityStrategy;
import com.aman.taskmanager.strategy.TaskPriorityService;
import com.aman.taskmanager.util.CollectionUtils;
import com.aman.taskmanager.util.TaskAnalytics;
import com.aman.taskmanager.util.TaskFormatter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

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
        } catch (ValidationException e) {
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

        // 1. Generic Pair<A, B> demo
        System.out.println("\n--- Generic Pair<A, B> demo ---");
        Pair<String, Integer> pair1 = Pair.of("hello", 42);
        System.out.println("Pair1: " + pair1);
        System.out.println("First:  " + pair1.first());
        System.out.println("Second: " + pair1.second());

        Pair<Long, Boolean> pair2 = new Pair<>(1L, true);
        System.out.println("Pair2: " + pair2);

        // 2. Generic method utility demo (filter & map)
        System.out.println("\n--- Generic method utility demo ---");
        List<String> words = List.of("alpha", "beta", "charlie", "delta");
        List<String> longWords = CollectionUtils.filter(words, s -> s.length() > 5);
        System.out.println("Filtered (length > 5): " + longWords);

        List<Integer> lengths = CollectionUtils.map(words, String::length);
        System.out.println("Mapped to lengths: " + lengths);

        // 3. Bounded type parameters demo (max & sum)
        System.out.println("\n--- Bounded type parameters ---");
        List<Integer> ints = List.of(10, 20, 5, 50, 30);
        List<Double> doubles = List.of(1.5, 2.5, 0.5, 10.0);

        System.out.println("max of integers: " + CollectionUtils.max(ints));
        System.out.println("max of doubles:  " + CollectionUtils.max(doubles));
        System.out.println("sum of integers: " + CollectionUtils.sum(ints));
        System.out.println("sum of doubles:  " + CollectionUtils.sum(doubles));

        // 4. Wildcards + PECS demo (copy & sumWildcard)
        System.out.println("\n--- Wildcards + PECS ---");
        List<Integer> src = List.of(1, 2, 3);
        List<Number> dest = new ArrayList<>();
        CollectionUtils.copy(dest, src);
        System.out.println("Copied Integer list into Number list: " + dest);

        List<Double> doublesSrc = List.of(1.1, 2.2, 3.3);
        List<Number> dest2 = new ArrayList<>();
        CollectionUtils.copy(dest2, doublesSrc);
        System.out.println("Copied Double list into Number list: " + dest2);

        System.out.println("sumWildcard(Integer list): " + CollectionUtils.sumWildcard(src));
        System.out.println("sumWildcard(Double list):  " + CollectionUtils.sumWildcard(doublesSrc));

        // 5. Type erasure demo
        System.out.println("\n--- Type erasure demo ---");
        List<String> stringList = new ArrayList<>();
        List<Integer> intList = new ArrayList<>();
        System.out.println("stringList.getClass() == intList.getClass(): "
                + (stringList.getClass() == intList.getClass()));

        // --- Exception hierarchy + chaining ---
        System.out.println();
        System.out.println("--- Exception hierarchy + chaining ---");

        // ValidationException — structured data
        try {
            new Task(1L, "   ");
        } catch (ValidationException e) {
            System.out.println("Validation failed:");
            System.out.println("  message: " + e.getMessage());
            System.out.println("  field:   " + e.getField());
        }

        // BusinessException — business rule violation
        try {
            Task t = new Task(99L, "Test task");
            t.markCompleted();
            t.markCompleted();   // second call → throws
        } catch (BusinessException e) {
            System.out.println("Business rule violated: " + e.getMessage());
        }

        // ResourceNotFoundException — structured data
        try {
            throw new ResourceNotFoundException("Task", 999L);
        } catch (ResourceNotFoundException e) {
            System.out.println("Resource not found:");
            System.out.println("  message:      " + e.getMessage());
            System.out.println("  resourceName: " + e.getResourceName());
            System.out.println("  resourceId:   " + e.getResourceId());
        }

        // Hierarchy: catch the base — all 3 are TaskManagerException
        try {
            new Task(1L, "");   // throws ValidationException
        } catch (TaskManagerException e) {
            System.out.println("Caught via base class: " + e.getClass().getSimpleName());
        }

        // --- Exception chaining demo ---
        System.out.println();
        System.out.println("--- Exception chaining demo ---");

        try {
            loadConfigFromBadSource();
        } catch (TaskManagerException e) {
            System.out.println("Top-level message: " + e.getMessage());
            System.out.println("Cause:             " + e.getCause().getMessage());
            System.out.println("Cause class:       " + e.getCause().getClass().getSimpleName());
        }

        // --- Streams API: TaskAnalytics ---
        System.out.println("\n--- Streams API: TaskAnalytics ---");

        Task st1 = new Task(101L, "Write docs", Priority.LOW);
        Task st2 = new Task(102L, "Fix login bug", Priority.HIGH);
        Task st3 = new Task(103L, "Code review", Priority.MEDIUM);
        Task st4 = new Task(104L, "Deploy to AWS", Priority.HIGH);

        st1.addTag(new Tag("docs"));
        st1.addTag(new Tag("writing"));
        st2.addTag(new Tag("bug"));
        st4.addTag(new Tag("aws"));
        st4.addTag(new Tag("deploy"));
        st3.markCompleted();

        List<Task> tasks = List.of(st1, st2, st3, st4);

        System.out.println("All tasks: " + tasks);
        System.out.println("\nHigh priority tasks:\n" + TaskAnalytics.filterByPriority(tasks, Priority.HIGH));
        System.out.println("\nSummaries:\n" + TaskAnalytics.toSummaries(tasks));
        System.out.println("\nGrouped by priority:\n" + TaskAnalytics.groupByPriority(tasks));
        System.out.println("\nTitles by priority:\n" + TaskAnalytics.titlesByPriority(tasks));
        System.out.println("\nPartitioned by completion:\n" + TaskAnalytics.partitionByCompletion(tasks));
        System.out.println("\nCount by priority:\n" + TaskAnalytics.countByPriority(tasks));
        System.out.println("\nTitles sorted:\n" + TaskAnalytics.titlesSorted(tasks));
        System.out.println("\nTitles joined: " + TaskAnalytics.titlesJoined(tasks));
        System.out.println("\nHighest priority task: " + TaskAnalytics.highestPriorityTask(tasks));
        System.out.println("\nFind task containing 'bug': " + TaskAnalytics.findByTitleContains(tasks, "bug"));
        System.out.println("\nTotal title length: " + TaskAnalytics.totalTitleLength(tasks));
        System.out.println("Total title length (reduce): " + TaskAnalytics.totalTitleLengthReduce(tasks));
        System.out.println("\nAny HIGH priority? " + TaskAnalytics.anyHighPriority(tasks));
        System.out.println("\nID -> title map: " + TaskAnalytics.idToTitle(tasks));

        // 1. Lazy Evaluation Demo
        System.out.println("\n--- Lazy evaluation demo ---");
        Stream<Task> lazyStream = tasks.stream()
                .filter(t -> {
                    System.out.println("Filtering: " + t.getTitle());
                    return t.getPriority() == Priority.HIGH;
                });
        System.out.println("Pipeline built — no filtering yet");
        long highCount = lazyStream.count(); // Terminal operation triggers execution
        System.out.println("High priority count: " + highCount);

        // 2. Short-Circuiting Demo
        System.out.println("\n--- Short-circuit demo ---");
        // anyMatch stops at first match — this is why streams are efficient
        boolean found = tasks.stream()
                .peek(t -> System.out.println("Checking: " + t.getTitle()))
                .anyMatch(t -> t.getPriority() == Priority.HIGH);
        System.out.println("Any HIGH found? " + found);

        // 3. flatMap Demo
        System.out.println("\n--- flatMap demo ---");
        System.out.println("Each task's tags:");
        tasks.forEach(t -> System.out.println("  " + t.getTitle() + " -> " + t.getTags()));
        System.out.println("All tags flattened: " + TaskAnalytics.allTags(tasks));

        // =========================================================================
        // MODULE 1.12: LAMBDAS & FUNCTIONAL INTERFACES
        // =========================================================================

        // --- Task 3: 5 Core Functional Interfaces + Primitives ---
        System.out.println();
        System.out.println("--- Functional interfaces: 5 core types ---");

        Task ft1 = new Task(201L, "URGENT: fix crash", Priority.LOW);
        Task ft2 = new Task(202L, "Update readme", Priority.LOW);
        Task ft3 = new Task(203L, "Long description of this task to test the length strategy", Priority.MEDIUM);
        List<Task> fTasks = List.of(ft1, ft2, ft3);

        // 1. Function<T, R> — transform T to R
        Function<Task, String> toTitle = Task::getTitle;
        System.out.println("Function<Task, String> — title of ft1: " + toTitle.apply(ft1));

        // 2. Predicate<T> — test T, return boolean
        Predicate<Task> isIncomplete = t -> !t.isCompleted();
        System.out.println("Predicate<Task> — ft1 incomplete? " + isIncomplete.test(ft1));

        // 3. Consumer<T> — side effect on T
        Consumer<Task> printTitle = t -> System.out.println("  Consumer: " + t.getTitle());
        printTitle.accept(ft1);

        // 4. Supplier<T> — produce a T
        Supplier<Task> defaultTask = () -> new Task(999L, "Default task");
        System.out.println("Supplier<Task> — default task: " + defaultTask.get());

        // 5. BiFunction<T, U, R> — two inputs -> R
        BiFunction<Long, String, Task> taskFactory = (id, title) -> new Task(id, title);
        System.out.println("BiFunction<Long, String, Task> — new: " + taskFactory.apply(300L, "From BiFunction"));

        // Primitive specializations
        ToIntFunction<Task> titleLength = t -> t.getTitle().length();
        System.out.println("ToIntFunction<Task> — title length: " + titleLength.applyAsInt(ft1));

        UnaryOperator<String> exclaim = s -> s + "!";
        System.out.println("UnaryOperator<String> — " + exclaim.apply("hello"));

        BinaryOperator<Integer> add = Integer::sum;
        System.out.println("BinaryOperator<Integer> — 5 + 7 = " + add.apply(5, 7));

        // --- Task 4: Strategy Pattern via Lambdas ---
        System.out.println();
        System.out.println("--- Strategy pattern via lambdas ---");

        TaskPriorityService service = new TaskPriorityService();

        PriorityStrategy keywordStrategy = t ->
                t.getTitle().toUpperCase().contains("URGENT") ? Priority.HIGH : Priority.MEDIUM;

        PriorityStrategy lengthStrategy = t ->
                t.getTitle().length() > 30 ? Priority.HIGH : Priority.LOW;

        PriorityStrategy alwaysHigh = t -> Priority.HIGH;

        System.out.println("Keyword strategy:");
        fTasks.forEach(t -> System.out.println("  " + t.getTitle()
                + " -> " + service.apply(t, keywordStrategy)));

        System.out.println("Length strategy:");
        fTasks.forEach(t -> System.out.println("  " + t.getTitle()
                + " -> " + service.apply(t, lengthStrategy)));

        System.out.println("Always high strategy:");
        fTasks.forEach(t -> System.out.println("  " + t.getTitle()
                + " -> " + service.apply(t, alwaysHigh)));

        PriorityStrategy combined = keywordStrategy.combineWith(lengthStrategy);
        System.out.println("Combined strategy (higher wins):");
        fTasks.forEach(t -> System.out.println("  " + t.getTitle()
                + " -> " + service.apply(t, combined)));

        // --- Task 5: Method References — All 4 Types ---
        System.out.println();
        System.out.println("--- Method references: 4 types ---");

        // Type 1: Static method
        Function<String, Integer> parser = Integer::parseInt;
        System.out.println("Type 1 static:       Integer::parseInt(\"42\") = " + parser.apply("42"));

        // Type 2: Instance method on specific object
        Consumer<String> printer = System.out::println;
        System.out.println("Type 2 instance-obj: System.out::println");
        printer.accept("  — printed via System.out::println");

        // Type 3: Instance method on parameter
        Function<Task, String> titleExtractor = Task::getTitle;
        System.out.println("Type 3 instance-param: Task::getTitle = " + titleExtractor.apply(ft1));

        // Type 4: Constructor
        BiFunction<Long, String, Task> taskConstructor = Task::new;
        System.out.println("Type 4 constructor:  Task::new = " + taskConstructor.apply(400L, "Built via constructor ref"));

        // Type 1 bonus: Static factory method reference
        Function<Task, TaskSummary> toSummary = TaskSummary::from;
        System.out.println("Static factory ref:  TaskSummary::from = " + toSummary.apply(ft1));

        // --- Task 6: Effectively Final — The Closure Rule ---
        System.out.println();
        System.out.println("--- Effectively final: the fix ---");

        int counter = 0;
        // Runnable broken = () -> System.out.println("Counter: " + counter); // Uncommenting causes compile error
        int captured = counter;
        Runnable r = () -> System.out.println("Captured counter: " + captured);
        counter++;
        r.run();
        System.out.println("counter is now: " + counter);

        // --- Task 7: Predicate Composition ---
        System.out.println();
        System.out.println("--- Predicate composition ---");

        Predicate<Task> isHigh = t -> t.getPriority() == Priority.HIGH;
        Predicate<Task> hasUrgentKeyword = t -> t.getTitle().toUpperCase().contains("URGENT");

        Predicate<Task> urgentIncomplete = isHigh.and(isIncomplete);
        Predicate<Task> urgentOrIncomplete = isHigh.or(isIncomplete);
        Predicate<Task> notHigh = isHigh.negate();
        Predicate<Task> urgentViaKeywordOrPriority = hasUrgentKeyword.or(isHigh);

        System.out.println("ft1 (LOW priority, incomplete, has 'URGENT'):");
        System.out.println("  isHigh:                     " + isHigh.test(ft1));
        System.out.println("  urgentIncomplete:           " + urgentIncomplete.test(ft1));
        System.out.println("  urgentOrIncomplete:         " + urgentOrIncomplete.test(ft1));
        System.out.println("  notHigh:                    " + notHigh.test(ft1));
        System.out.println("  urgentViaKeywordOrPriority: " + urgentViaKeywordOrPriority.test(ft1));

        Task ftHigh = new Task(204L, "Just a normal title", Priority.HIGH);
        System.out.println("ftHigh (HIGH priority, no URGENT keyword):");
        System.out.println("  isHigh:                     " + isHigh.test(ftHigh));
        System.out.println("  urgentViaKeywordOrPriority: " + urgentViaKeywordOrPriority.test(ftHigh));
    }

    // Simulate a low-level failure that's wrapped in a domain exception
    static void loadConfigFromBadSource() {
        try {
            throw new java.io.IOException("config.properties: permission denied");
        } catch (java.io.IOException e) {
            throw new TaskManagerException("Failed to load configuration", e);
        }
    }
}
