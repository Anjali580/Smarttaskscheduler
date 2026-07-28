package com.scheduler.dto;
public class TaskDependencyDTO {
    private int taskId; private int dependsOnTaskId;
    public int getTaskId() { return taskId; } public void setTaskId(int taskId) { this.taskId = taskId; }
    public int getDependsOnTaskId() { return dependsOnTaskId; } public void setDependsOnTaskId(int dependsOnTaskId) { this.dependsOnTaskId = dependsOnTaskId; }
}