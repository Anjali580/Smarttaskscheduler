package com.scheduler.dto;
public class ActivityLogDTO {
    private int id; private String action; private String timestamp; private String details;
    public int getId() { return id; } public void setId(int id) { this.id = id; }
    public String getAction() { return action; } public void setAction(String action) { this.action = action; }
    public String getTimestamp() { return timestamp; } public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public String getDetails() { return details; } public void setDetails(String details) { this.details = details; }
}