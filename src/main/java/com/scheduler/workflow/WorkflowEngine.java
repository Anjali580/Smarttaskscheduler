package com.scheduler.workflow;
import com.scheduler.db.TaskDAO;
import com.scheduler.dsa.TaskGraph;
import com.scheduler.dsa.TopologicalSort;
import com.scheduler.models.Task;
import com.scheduler.models.TaskDependency;
import java.sql.SQLException;
import java.util.List;
public class WorkflowEngine {
    private TaskGraph graph;
    private TaskDAO taskDAO;
    public WorkflowEngine(TaskDAO taskDAO) {
        this.graph = new TaskGraph();
        this.taskDAO = taskDAO;
    }
    public void loadDependencies() throws SQLException {
        List<TaskDependency> deps = taskDAO.getAllDependencies();
        for (TaskDependency d : deps) graph.addDependency(d.getTaskId(), d.getDependsOnTaskId());
        for (Task t : taskDAO.getAllTasks()) graph.addTask(t.getId());
    }
    public List<Integer> getExecutionOrder() {
        return TopologicalSort.sort(graph);
    }
    public void executeWorkflow() throws SQLException {
        List<Integer> executionOrder = getExecutionOrder();
        for (int taskId : executionOrder) {
            Task task = taskDAO.getTask(taskId);
            if (task != null && "PENDING".equals(task.getStatus())) {
                System.out.println("Executing Task ID: " + task.getId() + " - " + task.getTitle());
                taskDAO.updateTaskStatus(taskId, "COMPLETED");
            }
        }
    }
}