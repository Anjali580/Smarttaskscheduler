package com.scheduler.analytics;
import com.scheduler.models.Task;
import java.util.List;
public class AnalyticsService {
    public double calculateCompletionRate(List<Task> tasks, int days) {
        if (tasks.isEmpty()) return 0;
        long completed = tasks.stream().filter(t -> "COMPLETED".equals(t.getStatus())).count();
        return (completed * 100.0) / tasks.size();
    }
    public int calculateProductivityScore(List<Task> tasks) {
        return (int) tasks.stream().filter(t -> "COMPLETED".equals(t.getStatus())).count() * 10;
    }
}
