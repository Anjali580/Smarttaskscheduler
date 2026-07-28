package com.scheduler.exceptions;
public class DependencyException extends RuntimeException {
    public DependencyException(String message) { super(message); }
}