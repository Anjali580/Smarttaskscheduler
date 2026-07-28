package com.scheduler.repository;
import com.scheduler.db.TaskDAO;
import com.scheduler.models.Task;
import com.scheduler.exceptions.DatabaseException;
import java.sql.SQLException;
import java.util.List;
public class TaskRepositoryImpl implements TaskRepository {
    private TaskDAO dao = new TaskDAO();
    @Override public void add(Task entity) { try { dao.addTask(entity); } catch(SQLException e) { throw new DatabaseException("Failed to add task", e); } }
    @Override public Task get(int id) { try { return dao.getTask(id); } catch(SQLException e) { throw new DatabaseException("Failed to get task", e); } }
    @Override public List<Task> getAll() { try { return dao.getAllTasks(); } catch(SQLException e) { throw new DatabaseException("Failed to get tasks", e); } }
    @Override public void update(Task entity) { try { dao.updateTask(entity); } catch(SQLException e) { throw new DatabaseException("Failed to update task", e); } }
    @Override public void delete(int id) { try { dao.deleteTask(id); } catch(SQLException e) { throw new DatabaseException("Failed to delete task", e); } }
    @Override public void updateStatus(int taskId, String status) { try { dao.updateTaskStatus(taskId, status); } catch(SQLException e) { throw new DatabaseException("Failed to update task status", e); } }
}