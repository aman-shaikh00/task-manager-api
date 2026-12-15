package com.aman.taskmanager.notification;

import com.aman.taskmanager.model.Task;

public class LoggingNotifier implements Notifier {

    @Override
    public void notifyTaskCompleted(Task task) {
        // In Phase 3 we'll replace this with SLF4J. For now, formatted console "log"
        System.out.println("LOG | TASK_COMPLETED | id=" + task.getId()
                + " | title=" + task.getTitle()
                + " | priority=" + task.getPriority());
    }

    @Override
    public String getName() {
        return "Logging";
    }
}
