package com.aman.taskmanager.strategy;

import com.aman.taskmanager.model.Priority;
import com.aman.taskmanager.model.Task;

@FunctionalInterface
public interface PriorityStrategy {

    // Single abstract method (enforced by @FunctionalInterface)
    Priority calculate(Task task);

    // Default method for composition (does not break @FunctionalInterface)
    default PriorityStrategy combineWith(PriorityStrategy other) {
        return task -> {
            Priority a = this.calculate(task);
            Priority b = other.calculate(task);
            return a.ordinal() >= b.ordinal() ? a : b;
        };
    }
}
