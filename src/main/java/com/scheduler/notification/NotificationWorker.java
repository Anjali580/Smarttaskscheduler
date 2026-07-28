package com.scheduler.notification;

import com.scheduler.models.Notification;

public class NotificationWorker implements Runnable {
    private NotificationQueue queue;
    private volatile boolean running = true;

    public NotificationWorker(NotificationQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Notification notification = queue.consume();
                processNotification(notification);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("NotificationWorker interrupted. Shutting down.");
                running = false;
            }
        }
    }

    private void processNotification(Notification notification) {
        System.out.println("Processing Notification [ID: " + notification.getId() + "] " +
                "Task ID: " + notification.getTaskId() + " - Message: " + notification.getMessage());
        // In a real application, send email, SMS, push notification, etc.
        notification.setStatus("SENT");
    }

    public void stop() {
        running = false;
    }
}
