package com.scheduler.exceptions;
public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(String message) { super(message); }
}