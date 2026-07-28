package com.scheduler.strategy;
import com.scheduler.models.Task;
import java.util.List;
import java.util.stream.Collectors;
public class PriorityScheduler implements SchedulingStrategy {
    @Override public List<Task> schedule(List<Task> tasks) {
        return tasks.stream().sorted((t1, t2) -> Integer.compare(t2.getPriority(), t1.getPriority())).collect(Collectors.toList());
    }
}