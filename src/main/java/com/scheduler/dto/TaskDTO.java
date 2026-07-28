package com.scheduler.dto;
public class TaskDTO {
    private int id; private String title; private String description; private int categoryId; private String dueDate; private int priority; private String status; private boolean isRecurring; private String cronExpression;
    public int getId() { return id; } public void setId(int id) { this.id = id; }
    public String getTitle() { return title; } public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public int getCategoryId() { return categoryId; } public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getDueDate() { return dueDate; } public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public int getPriority() { return priority; } public void setPriority(int priority) { this.priority = priority; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
    public boolean isRecurring() { return isRecurring; } public void setRecurring(boolean recurring) { this.isRecurring = recurring; }
    public String getCronExpression() { return cronExpression; } public void setCronExpression(String cronExpression) { this.cronExpression = cronExpression; }
}