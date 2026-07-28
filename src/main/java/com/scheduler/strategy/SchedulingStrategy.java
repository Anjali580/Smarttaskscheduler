package com.scheduler.strategy;
import com.scheduler.models.Task;
import java.util.List;
public interface SchedulingStrategy {
    List<Task> schedule(List<Task> tasks);
}