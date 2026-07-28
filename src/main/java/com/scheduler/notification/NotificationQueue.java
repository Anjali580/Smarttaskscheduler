package com.scheduler.notification;

import com.scheduler.models.Notification;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class NotificationQueue {
    private BlockingQueue<Notification> queue;

    public NotificationQueue() {
        this.queue = new LinkedBlockingQueue<>();
    }

    public void produce(Notification notification) {
        try {
            queue.put(notification);
            System.out.println("Produced notification for Task ID: " + notification.getTaskId());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Producer interrupted");
        }
    }

    public Notification consume() throws InterruptedException {
        return queue.take(); // Blocks until a notification is available
    }
}
