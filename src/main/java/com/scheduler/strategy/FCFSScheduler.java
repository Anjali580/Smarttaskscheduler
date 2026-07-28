package com.scheduler.strategy;
import com.scheduler.models.Task;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Comparator;
public class FCFSScheduler implements SchedulingStrategy {
    @Override public List<Task> schedule(List<Task> tasks) {
        return tasks.stream().sorted(Comparator.comparingInt(Task::getId)).collect(Collectors.toList());
    }
}