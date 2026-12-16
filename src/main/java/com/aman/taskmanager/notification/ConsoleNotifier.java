package com.aman.taskmanager.notification;

import com.aman.taskmanager.model.Task;

public class ConsoleNotifier implements Notifier {

    @Override
    public void notifyTaskCompleted(Task task) {
        System.out.println("[ConsoleNotifier] Task completed: " + task.getTitle());
    }

    @Override
    public String getName() {
        return "Console";
    }
    @Override
    public void notifyTaskCreated(Task task) {
        System.out.println("[ConsoleNotifier] ★ NEW TASK: " + task.getTitle()
                + " (priority=" + task.getPriority() + ")");
    }
}
