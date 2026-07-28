package com.scheduler.mapper;
import com.scheduler.models.Task;
import com.scheduler.dto.TaskDTO;
public class TaskMapper implements Mapper<Task, TaskDTO> {
    @Override public TaskDTO toDTO(Task entity) {
        TaskDTO dto = new TaskDTO(); dto.setId(entity.getId()); dto.setTitle(entity.getTitle()); dto.setDescription(entity.getDescription()); dto.setCategoryId(entity.getCategoryId()); dto.setDueDate(entity.getDueDate()); dto.setPriority(entity.getPriority()); dto.setStatus(entity.getStatus()); dto.setRecurring(entity.isRecurring()); dto.setCronExpression(entity.getCronExpression()); return dto;
    }
    @Override public Task toEntity(TaskDTO dto) {
        return new Task.TaskBuilder(dto.getTitle()).id(dto.getId()).description(dto.getDescription()).categoryId(dto.getCategoryId()).dueDate(dto.getDueDate()).priority(dto.getPriority()).status(dto.getStatus()).isRecurring(dto.isRecurring()).cronExpression(dto.getCronExpression()).build();
    }
}