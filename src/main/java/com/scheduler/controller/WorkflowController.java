package com.scheduler.controller;
import com.scheduler.workflow.WorkflowEngine;
import com.scheduler.db.TaskDAO;
import com.scheduler.models.TaskDependency;
import java.util.Scanner;
public class WorkflowController {
    private TaskDAO taskDAO = new TaskDAO();
    private WorkflowEngine engine = new WorkflowEngine(taskDAO);
    public void addDependency(Scanner scanner) {
        try {
            System.out.println("\n--- 🔗 Link Tasks ---");
            System.out.println("Set up a rule where one task cannot start until another is finished.");
            System.out.print("👉 Enter the ID of the Dependent Task (the one waiting): "); int taskId = Integer.parseInt(scanner.nextLine());
            System.out.print("👉 Enter the ID of the Prerequisite Task (the one that must finish first): "); int depId = Integer.parseInt(scanner.nextLine());
            taskDAO.addTaskDependency(new TaskDependency(taskId, depId));
            System.out.println("✅ Dependency successfully added! Task " + taskId + " will now wait for Task " + depId + ".");
        } catch (Exception e) {
            System.out.println("Error adding dependency: " + e.getMessage());
        }
    }
    public void runWorkflow() {
        try {
            engine.loadDependencies();
            engine.executeWorkflow();
            System.out.println("Workflow executed successfully.");
        } catch (Exception e) {
            System.out.println("Error running workflow: " + e.getMessage());
        }
    }
}