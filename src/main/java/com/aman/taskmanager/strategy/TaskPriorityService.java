package com.aman.taskmanager.strategy;

import com.aman.taskmanager.model.Priority;
import com.aman.taskmanager.model.Task;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TaskPriorityService {

    public Priority apply(Task task, PriorityStrategy strategy) {
        return strategy.calculate(task);
    }

    public Map<Priority, List<Task>> groupByStrategy(List<Task> tasks, PriorityStrategy strategy) {
        return tasks.stream()
                .collect(Collectors.groupingBy(strategy::calculate));
    }

    public List<Task> sortByStrategy(List<Task> tasks, PriorityStrategy strategy) {
        Function<Task, Priority> priorityFn = strategy::calculate;
        return tasks.stream()
                .sorted((a, b) -> priorityFn.apply(b).ordinal() - priorityFn.apply(a).ordinal())
                .collect(Collectors.toList());
    }
}
