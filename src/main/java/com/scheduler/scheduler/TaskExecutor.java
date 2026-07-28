package com.scheduler.scheduler;

import com.scheduler.models.Task;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TaskExecutor {
    private ExecutorService executorService;

    public TaskExecutor(int poolSize) {
        this.executorService = Executors.newFixedThreadPool(poolSize);
    }

    public void submitTask(Task task, Runnable taskLogic) {
        executorService.submit(() -> {
            System.out.println("Starting task execution: " + task.getTitle() + " on thread " + Thread.currentThread().getName());
            try {
                taskLogic.run();
                System.out.println("Finished task execution: " + task.getTitle());
            } catch (Exception e) {
                System.err.println("Error executing task " + task.getTitle() + ": " + e.getMessage());
            }
        });
    }

    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
    }
}
