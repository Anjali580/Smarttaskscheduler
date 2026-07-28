package com.scheduler.models;

import java.io.Serializable;

public class Task implements Serializable {
    private int id;
    private String title;
    private String description;
    private int categoryId;
    private String dueDate;
    private int priority;
    private String status;
    private boolean isRecurring;
    private String cronExpression;

    private Task(TaskBuilder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.description = builder.description;
        this.categoryId = builder.categoryId;
        this.dueDate = builder.dueDate;
        this.priority = builder.priority;
        this.status = builder.status;
        this.isRecurring = builder.isRecurring;
        this.cronExpression = builder.cronExpression;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public boolean isRecurring() { return isRecurring; }
    public void setRecurring(boolean recurring) { isRecurring = recurring; }
    public String getCronExpression() { return cronExpression; }
    public void setCronExpression(String cronExpression) { this.cronExpression = cronExpression; }

    public static class TaskBuilder {
        private int id;
        private String title;
        private String description;
        private int categoryId;
        private String dueDate;
        private int priority;
        private String status = "PENDING";
        private boolean isRecurring = false;
        private String cronExpression;

        public TaskBuilder(String title) {
            this.title = title;
        }

        public TaskBuilder id(int id) { this.id = id; return this; }
        public TaskBuilder description(String description) { this.description = description; return this; }
        public TaskBuilder categoryId(int categoryId) { this.categoryId = categoryId; return this; }
        public TaskBuilder dueDate(String dueDate) { this.dueDate = dueDate; return this; }
        public TaskBuilder priority(int priority) { this.priority = priority; return this; }
        public TaskBuilder status(String status) { this.status = status; return this; }
        public TaskBuilder isRecurring(boolean isRecurring) { this.isRecurring = isRecurring; return this; }
        public TaskBuilder cronExpression(String cronExpression) { this.cronExpression = cronExpression; return this; }

        public Task build() {
            return new Task(this);
        }
    }
}
