package com.scheduler.reporting;
import com.scheduler.models.Task;
import com.scheduler.repository.TaskRepository;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class TXTExporter {
    private TaskRepository taskRepository;
    
    public TXTExporter(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void exportTasks(String filePath) {
        List<Task> tasks = taskRepository.getAll();
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("===============================\n");
            writer.write("   Task Scheduler TXT Report   \n");
            writer.write("===============================\n\n");
            for (Task t : tasks) {
                writer.write("Task ID:     " + t.getId() + "\n");
                writer.write("Title:       " + t.getTitle() + "\n");
                writer.write("Description: " + t.getDescription() + "\n");
                writer.write("Priority:    " + t.getPriority() + "\n");
                writer.write("Status:      " + t.getStatus() + "\n");
                writer.write("Due Date:    " + t.getDueDate() + "\n");
                writer.write("-------------------------------\n");
            }
            System.out.println("Data exported to " + filePath + " successfully.");
        } catch (IOException e) {
            System.out.println("Error exporting to TXT: " + e.getMessage());
        }
    }
}
