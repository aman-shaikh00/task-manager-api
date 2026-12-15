package com.aman.taskmanager.notification;

import com.aman.taskmanager.model.Task;

public class EmailNotifierStub implements Notifier {

    @Override
    public void notifyTaskCompleted(Task task) {
        System.out.println("[EmailNotifier] (stub) Would email about task: " + task.getTitle());
    }

    @Override
    public String getName() {
        return "Email";
    }
}
