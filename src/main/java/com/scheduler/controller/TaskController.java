package com.scheduler.controller;
import com.scheduler.service.TaskService;
import com.scheduler.dto.TaskDTO;
import java.util.List;
public class TaskController {
    private TaskService service;
    public TaskController(TaskService service) { this.service = service; }
    public void addTask(String title, String desc, int priority, String dueDate) {
        TaskDTO dto = new TaskDTO(); dto.setTitle(title); dto.setDescription(desc); dto.setPriority(priority); dto.setDueDate(dueDate); dto.setStatus("PENDING"); dto.setCategoryId(1);
        service.createTask(dto);
    }
    public void listTasks() {
        List<TaskDTO> tasks = service.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("📭 No tasks found. Create one from the main menu!");
            return;
        }
        System.out.println("\n-------------------------------------------------------------");
        System.out.printf("%-5s | %-20s | %-12s | %-10s%n", "ID", "Title", "Status", "Priority");
        System.out.println("-------------------------------------------------------------");
        tasks.forEach(t -> System.out.printf("%-5d | %-20s | %-12s | %-10d%n", t.getId(), t.getTitle(), t.getStatus(), t.getPriority()));
        System.out.println("-------------------------------------------------------------");
    }
    public void deleteTask(int id) { service.deleteTask(id); }
}