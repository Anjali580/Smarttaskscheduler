package com.scheduler.dto;
public class NotificationDTO {
    private int id; private int taskId; private String message; private String scheduledTime; private String status;
    public int getId() { return id; } public void setId(int id) { this.id = id; }
    public int getTaskId() { return taskId; } public void setTaskId(int taskId) { this.taskId = taskId; }
    public String getMessage() { return message; } public void setMessage(String message) { this.message = message; }
    public String getScheduledTime() { return scheduledTime; } public void setScheduledTime(String scheduledTime) { this.scheduledTime = scheduledTime; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
}