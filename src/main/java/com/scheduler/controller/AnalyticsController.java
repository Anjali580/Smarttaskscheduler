package com.scheduler.controller;
import com.scheduler.analytics.AnalyticsService;
import com.scheduler.db.TaskDAO;
import com.scheduler.models.Task;
import java.sql.SQLException;
import java.util.List;
public class AnalyticsController {
    private AnalyticsService service = new AnalyticsService();
    private TaskDAO taskDAO = new TaskDAO();
    public void viewAnalytics() {
        try {
            List<Task> tasks = taskDAO.getAllTasks();
            System.out.println("-- Analytics --");
            System.out.println("Completion Rate (Sliding Window): " + service.calculateCompletionRate(tasks, 7) + "%");
            System.out.println("Productivity Score: " + service.calculateProductivityScore(tasks));
        } catch (SQLException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }
}