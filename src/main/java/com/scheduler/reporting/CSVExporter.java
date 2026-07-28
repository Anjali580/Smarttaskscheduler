package com.scheduler.reporting;
import com.scheduler.models.Task;
import com.scheduler.repository.TaskRepository;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVExporter {
    private TaskRepository taskRepository;
    
    public CSVExporter(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void exportTasks(String filePath) {
        List<Task> tasks = taskRepository.getAll();
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("ID,Title,Description,Priority,Status,DueDate\n");
            for (Task t : tasks) {
                writer.write(String.format("%d,%s,%s,%d,%s,%s\n", 
                    t.getId(), escape(t.getTitle()), escape(t.getDescription()), 
                    t.getPriority(), t.getStatus(), t.getDueDate()));
            }
            System.out.println("Data exported to " + filePath + " successfully.");
        } catch (IOException e) {
            System.out.println("Error exporting to CSV: " + e.getMessage());
        }
    }

    private String escape(String value) {
        if (value == null) return "";
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
