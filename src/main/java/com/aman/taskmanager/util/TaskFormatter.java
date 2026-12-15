package com.aman.taskmanager.util;

import com.aman.taskmanager.model.Task;

public class TaskFormatter {

    // 1. Just the title
    public String format(Task task) {
        return task.getTitle();
    }

    // 2. Title + priority
    public String format(Task task, boolean includePriority) {
        if (!includePriority) return format(task);
        return "[" + task.getPriority() + "] " + task.getTitle();
    }

    // 3. Title + custom prefix
    public String format(String prefix, Task task) {
        return prefix + " " + task.getTitle();
    }

    // 4. Title + prefix + priority
    public String format(String prefix, Task task, boolean includePriority) {
        String base = format(task, includePriority);
        return prefix + " " + base;
    }
}
