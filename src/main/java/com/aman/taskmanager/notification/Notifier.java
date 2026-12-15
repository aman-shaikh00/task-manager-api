package com.aman.taskmanager.notification;

import com.aman.taskmanager.model.Task;

public interface Notifier {

    void notifyTaskCompleted(Task task);

    String getName();
}
