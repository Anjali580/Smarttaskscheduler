package com.scheduler.task;

import com.scheduler.models.Task;

public class TaskFactory {

    public static Task createOneTimeTask(String title, String description, int categoryId, String dueDate, int priority) {
        return new Task.TaskBuilder(title)
                .description(description)
                .categoryId(categoryId)
                .dueDate(dueDate)
                .priority(priority)
                .isRecurring(false)
                .build();
    }

    public static Task createRecurringTask(String title, String description, int categoryId, String cronExpression, int priority) {
        return new Task.TaskBuilder(title)
                .description(description)
                .categoryId(categoryId)
                .cronExpression(cronExpression)
                .priority(priority)
                .isRecurring(true)
                .build();
    }
}
