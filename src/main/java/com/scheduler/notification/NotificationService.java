package com.scheduler.notification;

import com.scheduler.models.Notification;

public class NotificationService implements TaskObserver {
    private NotificationQueue queue;

    public NotificationService(NotificationQueue queue) {
        this.queue = queue;
    }

    @Override
    public void onTaskCompleted(int taskId, String taskTitle) {
        Notification notification = new Notification(0, taskId, "Task '" + taskTitle + "' completed successfully.", "", "PENDING");
        queue.produce(notification);
    }

    @Override
    public void onTaskFailed(int taskId, String taskTitle, String reason) {
        Notification notification = new Notification(0, taskId, "Task '" + taskTitle + "' failed. Reason: " + reason, "", "PENDING");
        queue.produce(notification);
    }
}
