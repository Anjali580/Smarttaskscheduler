package com.scheduler.notification;

public interface TaskObserver {
    void onTaskCompleted(int taskId, String taskTitle);
    void onTaskFailed(int taskId, String taskTitle, String reason);
}
