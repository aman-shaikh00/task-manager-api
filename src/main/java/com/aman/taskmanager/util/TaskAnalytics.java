package com.aman.taskmanager.util;

import com.aman.taskmanager.model.Priority;
import com.aman.taskmanager.model.Tag;
import com.aman.taskmanager.model.Task;
import com.aman.taskmanager.model.TaskSummary;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Stream-based analytics utilities for Task collections.
 */
public final class TaskAnalytics {

    private TaskAnalytics() { }

    /** 1. Filter tasks by priority. */
    public static List<Task> filterByPriority(List<Task> tasks, Priority priority) {
        return tasks.stream()
                .filter(t -> t.getPriority() == priority)
                .collect(Collectors.toList());
    }

    /** 2. Convert each Task to its TaskSummary. */
    public static List<TaskSummary> toSummaries(List<Task> tasks) {
        return tasks.stream()
                .map(TaskSummary::from)
                .collect(Collectors.toList());
    }

    /** 3. Group tasks by priority. */
    public static Map<Priority, List<Task>> groupByPriority(List<Task> tasks) {
        return tasks.stream()
                .collect(Collectors.groupingBy(Task::getPriority));
    }

    /** 4. Group task titles by priority (groupingBy + mapping downstream). */
    public static Map<Priority, List<String>> titlesByPriority(List<Task> tasks) {
        return tasks.stream()
                .collect(Collectors.groupingBy(
                        Task::getPriority,
                        Collectors.mapping(Task::getTitle, Collectors.toList())
                ));
    }

    /** 5. Partition tasks by completion status. */
    public static Map<Boolean, List<Task>> partitionByCompletion(List<Task> tasks) {
        return tasks.stream()
                .collect(Collectors.partitioningBy(Task::isCompleted));
    }

    /** 6. Count tasks per priority. */
    public static Map<Priority, Long> countByPriority(List<Task> tasks) {
        return tasks.stream()
                .collect(Collectors.groupingBy(
                        Task::getPriority,
                        Collectors.counting()
                ));
    }

    /** 7. Sorted list of task titles. */
    public static List<String> titlesSorted(List<Task> tasks) {
        return tasks.stream()
                .map(Task::getTitle)
                .sorted()
                .collect(Collectors.toList());
    }

    /** 8. Join all titles with a separator. */
    public static String titlesJoined(List<Task> tasks) {
        return tasks.stream()
                .map(Task::getTitle)
                .collect(Collectors.joining(", "));
    }

    /** 9. All unique tags across all tasks (flatMap). */
    public static Set<Tag> allTags(List<Task> tasks) {
        return tasks.stream()
                .flatMap(t -> t.getTags().stream())
                .collect(Collectors.toSet());
    }

    /** 10. Highest priority task (max + Optional). */
    public static Optional<Task> highestPriorityTask(List<Task> tasks) {
        return tasks.stream()
                .max(Comparator.comparing(Task::getPriority));
    }

    /** 11. First task matching a title substring (findFirst + Optional). */
    public static Optional<Task> findByTitleContains(List<Task> tasks, String keyword) {
        return tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .findFirst();
    }

    /** 12. Total title length (mapToInt + sum). */
    public static int totalTitleLength(List<Task> tasks) {
        return tasks.stream()
                .mapToInt(t -> t.getTitle().length())
                .sum();
    }

    /** 13. Total title length using reduce (alternative to mapToInt.sum). */
    public static int totalTitleLengthReduce(List<Task> tasks) {
        return tasks.stream()
                .map(t -> t.getTitle().length())
                .reduce(0, Integer::sum);
    }

    /** 14. Check if any HIGH priority task exists (anyMatch short-circuit). */
    public static boolean anyHighPriority(List<Task> tasks) {
        return tasks.stream()
                .anyMatch(t -> t.getPriority() == Priority.HIGH);
    }

    /** 15. Map task id to title (toMap). */
    public static Map<Long, String> idToTitle(List<Task> tasks) {
        return tasks.stream()
                .collect(Collectors.toMap(Task::getId, Task::getTitle));
    }
}

