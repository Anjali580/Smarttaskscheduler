package com.scheduler.service;
import com.scheduler.dto.TaskDTO;
import com.scheduler.mapper.TaskMapper;
import com.scheduler.repository.TaskRepository;
import com.scheduler.models.Task;
import com.scheduler.exceptions.TaskNotFoundException;
import java.util.List;
import java.util.stream.Collectors;
public class TaskService {
    private TaskRepository repository;
    private TaskMapper mapper;
    public TaskService(TaskRepository repository) { this.repository = repository; this.mapper = new TaskMapper(); }
    public void createTask(TaskDTO taskDTO) { repository.add(mapper.toEntity(taskDTO)); }
    public TaskDTO getTask(int id) { Task task = repository.get(id); if (task == null) throw new TaskNotFoundException("Task " + id + " not found"); return mapper.toDTO(task); }
    public List<TaskDTO> getAllTasks() { return repository.getAll().stream().map(mapper::toDTO).collect(Collectors.toList()); }
    public void updateTask(TaskDTO taskDTO) { repository.update(mapper.toEntity(taskDTO)); }
    public void deleteTask(int id) { repository.delete(id); }
}