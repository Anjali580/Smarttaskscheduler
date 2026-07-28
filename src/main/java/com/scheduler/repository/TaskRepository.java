package com.scheduler.repository;
import com.scheduler.models.Task;
public interface TaskRepository extends Repository<Task> {
    void updateStatus(int taskId, String status);
}