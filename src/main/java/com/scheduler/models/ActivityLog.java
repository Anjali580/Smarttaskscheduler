package com.scheduler.models;

public class ActivityLog {
    private int id;
    private String action;
    private String timestamp;
    private String details;

    public ActivityLog(int id, String action, String timestamp, String details) {
        this.id = id;
        this.action = action;
        this.timestamp = timestamp;
        this.details = details;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
