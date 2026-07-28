package com.scheduler.db;

import com.scheduler.models.Task;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    private Connection connection;

    public TaskDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    public void addTask(Task task) throws SQLException {
        String query = "INSERT INTO Tasks (title, description, categoryId, dueDate, priority, status, isRecurring, cronExpression) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, task.getTitle());
            stmt.setString(2, task.getDescription());
            stmt.setInt(3, task.getCategoryId());
            stmt.setString(4, task.getDueDate());
            stmt.setInt(5, task.getPriority());
            stmt.setString(6, task.getStatus());
            stmt.setBoolean(7, task.isRecurring());
            stmt.setString(8, task.getCronExpression());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    task.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public Task getTask(int id) throws SQLException {
        String query = "SELECT * FROM Tasks WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Task.TaskBuilder(rs.getString("title"))
                            .id(rs.getInt("id"))
                            .description(rs.getString("description"))
                            .categoryId(rs.getInt("categoryId"))
                            .dueDate(rs.getString("dueDate"))
                            .priority(rs.getInt("priority"))
                            .status(rs.getString("status"))
                            .isRecurring(rs.getBoolean("isRecurring"))
                            .cronExpression(rs.getString("cronExpression"))
                            .build();
                }
            }
        }
        return null;
    }

    public List<Task> getAllTasks() throws SQLException {
        List<Task> tasks = new ArrayList<>();
        String query = "SELECT * FROM Tasks";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Task task = new Task.TaskBuilder(rs.getString("title"))
                        .id(rs.getInt("id"))
                        .description(rs.getString("description"))
                        .categoryId(rs.getInt("categoryId"))
                        .dueDate(rs.getString("dueDate"))
                        .priority(rs.getInt("priority"))
                        .status(rs.getString("status"))
                        .isRecurring(rs.getBoolean("isRecurring"))
                        .cronExpression(rs.getString("cronExpression"))
                        .build();
                tasks.add(task);
            }
        }
        return tasks;
    }

    public void updateTask(Task task) throws SQLException {
        String query = "UPDATE Tasks SET title = ?, description = ?, categoryId = ?, dueDate = ?, priority = ?, status = ?, isRecurring = ?, cronExpression = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, task.getTitle());
            stmt.setString(2, task.getDescription());
            stmt.setInt(3, task.getCategoryId());
            stmt.setString(4, task.getDueDate());
            stmt.setInt(5, task.getPriority());
            stmt.setString(6, task.getStatus());
            stmt.setBoolean(7, task.isRecurring());
            stmt.setString(8, task.getCronExpression());
            stmt.setInt(9, task.getId());
            stmt.executeUpdate();
        }
    }

    public void updateTaskStatus(int taskId, String status) throws SQLException {
        String query = "UPDATE Tasks SET status = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, status);
            stmt.setInt(2, taskId);
            stmt.executeUpdate();
        }
    }

    
    public void addTaskDependency(com.scheduler.models.TaskDependency dep) throws SQLException {
        String query = "INSERT INTO TaskDependencies (taskId, dependsOnTaskId) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, dep.getTaskId()); stmt.setInt(2, dep.getDependsOnTaskId()); stmt.executeUpdate();
        }
    }
    public java.util.List<com.scheduler.models.TaskDependency> getAllDependencies() throws SQLException {
        java.util.List<com.scheduler.models.TaskDependency> deps = new java.util.ArrayList<>();
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery("SELECT * FROM TaskDependencies")) {
            while(rs.next()) deps.add(new com.scheduler.models.TaskDependency(rs.getInt("taskId"), rs.getInt("dependsOnTaskId")));
        }
        return deps;
    }

    public void deleteTask(int taskId) throws SQLException {
        String query = "DELETE FROM Tasks WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, taskId);
            stmt.executeUpdate();
        }
    }
}
