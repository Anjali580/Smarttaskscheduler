package com.scheduler.command;

public interface Command {
    void execute();
    void undo();
}
