package com.scheduler.priority;

import com.scheduler.models.Task;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityManager {
    private PriorityQueue<Task> taskQueue;

    public PriorityManager() {
        // PriorityQueue ordered by priority (higher number = higher priority), then by ID (FIFO for same priority)
        this.taskQueue = new PriorityQueue<>(new Comparator<Task>() {
            @Override
            public int compare(Task t1, Task t2) {
                if (t1.getPriority() != t2.getPriority()) {
                    return Integer.compare(t2.getPriority(), t1.getPriority()); // Max-heap based on priority
                }
                return Integer.compare(t1.getId(), t2.getId());
            }
        });
    }

    public void addTask(Task task) {
        taskQueue.offer(task);
    }

    public Task getNextTask() {
        return taskQueue.poll();
    }

    public Task peekNextTask() {
        return taskQueue.peek();
    }

    public boolean isEmpty() {
        return taskQueue.isEmpty();
    }
}
