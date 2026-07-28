package com.scheduler.command;

import com.scheduler.db.TaskDAO;
import com.scheduler.models.Task;

public class AddTaskCommand implements Command {
    private TaskDAO taskDAO;
    private Task task;

    public AddTaskCommand(TaskDAO taskDAO, Task task) {
        this.taskDAO = taskDAO;
        this.task = task;
    }

    @Override
    public void execute() {
        try {
            taskDAO.addTask(task);
            System.out.println("Task added: " + task.getTitle());
        } catch (Exception e) {
            System.err.println("Failed to add task: " + e.getMessage());
        }
    }

    @Override
    public void undo() {
        try {
            taskDAO.deleteTask(task.getId());
            System.out.println("Undone add task: " + task.getTitle());
        } catch (Exception e) {
            System.err.println("Failed to undo add task: " + e.getMessage());
        }
    }
}
