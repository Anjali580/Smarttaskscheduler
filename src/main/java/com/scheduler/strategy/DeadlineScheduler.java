package com.scheduler.strategy;
import com.scheduler.models.Task;
import java.util.List;
public class DeadlineScheduler implements SchedulingStrategy {
    @Override public List<Task> schedule(List<Task> tasks) { return tasks; }
}