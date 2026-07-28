import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Generator4 {
    public static void main(String[] args) throws Exception {
        // Update TaskDAO
        String daoPath = "src/main/java/com/scheduler/db/TaskDAO.java";
        String daoContent = new String(Files.readAllBytes(Paths.get(daoPath)));
        String newMethods = "\n    public void addTaskDependency(com.scheduler.models.TaskDependency dep) throws SQLException {\n" +
                            "        String query = \"INSERT INTO TaskDependencies (taskId, dependsOnTaskId) VALUES (?, ?)\";\n" +
                            "        try (PreparedStatement stmt = connection.prepareStatement(query)) {\n" +
                            "            stmt.setInt(1, dep.getTaskId()); stmt.setInt(2, dep.getDependsOnTaskId()); stmt.executeUpdate();\n" +
                            "        }\n" +
                            "    }\n" +
                            "    public java.util.List<com.scheduler.models.TaskDependency> getAllDependencies() throws SQLException {\n" +
                            "        java.util.List<com.scheduler.models.TaskDependency> deps = new java.util.ArrayList<>();\n" +
                            "        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(\"SELECT * FROM TaskDependencies\")) {\n" +
                            "            while(rs.next()) deps.add(new com.scheduler.models.TaskDependency(rs.getInt(\"taskId\"), rs.getInt(\"dependsOnTaskId\")));\n" +
                            "        }\n" +
                            "        return deps;\n" +
                            "    }\n";
        daoContent = daoContent.replace("public void deleteTask(int taskId) throws SQLException {", newMethods + "\n    public void deleteTask(int taskId) throws SQLException {");
        Files.write(Paths.get(daoPath), daoContent.getBytes());

        // Update WorkflowEngine
        String wePath = "src/main/java/com/scheduler/workflow/WorkflowEngine.java";
        String weContent = "package com.scheduler.workflow;\n" +
                           "import com.scheduler.db.TaskDAO;\n" +
                           "import com.scheduler.dsa.TaskGraph;\n" +
                           "import com.scheduler.dsa.TopologicalSort;\n" +
                           "import com.scheduler.models.Task;\n" +
                           "import com.scheduler.models.TaskDependency;\n" +
                           "import java.sql.SQLException;\n" +
                           "import java.util.List;\n" +
                           "public class WorkflowEngine {\n" +
                           "    private TaskGraph graph;\n" +
                           "    private TaskDAO taskDAO;\n" +
                           "    public WorkflowEngine(TaskDAO taskDAO) {\n" +
                           "        this.graph = new TaskGraph();\n" +
                           "        this.taskDAO = taskDAO;\n" +
                           "    }\n" +
                           "    public void loadDependencies() throws SQLException {\n" +
                           "        List<TaskDependency> deps = taskDAO.getAllDependencies();\n" +
                           "        for (TaskDependency d : deps) graph.addDependency(d.getTaskId(), d.getDependsOnTaskId());\n" +
                           "        for (Task t : taskDAO.getAllTasks()) graph.addTask(t.getId());\n" +
                           "    }\n" +
                           "    public List<Integer> getExecutionOrder() {\n" +
                           "        return TopologicalSort.sort(graph);\n" +
                           "    }\n" +
                           "    public void executeWorkflow() throws SQLException {\n" +
                           "        List<Integer> executionOrder = getExecutionOrder();\n" +
                           "        for (int taskId : executionOrder) {\n" +
                           "            Task task = taskDAO.getTask(taskId);\n" +
                           "            if (task != null && \"PENDING\".equals(task.getStatus())) {\n" +
                           "                System.out.println(\"Executing Task ID: \" + task.getId() + \" - \" + task.getTitle());\n" +
                           "                taskDAO.updateTaskStatus(taskId, \"COMPLETED\");\n" +
                           "            }\n" +
                           "        }\n" +
                           "    }\n" +
                           "}";
        Files.write(Paths.get(wePath), weContent.getBytes());

        // Update WorkflowController
        String wcPath = "src/main/java/com/scheduler/controller/WorkflowController.java";
        String wcContent = "package com.scheduler.controller;\n" +
                           "import com.scheduler.workflow.WorkflowEngine;\n" +
                           "import com.scheduler.db.TaskDAO;\n" +
                           "import com.scheduler.models.TaskDependency;\n" +
                           "import java.util.Scanner;\n" +
                           "public class WorkflowController {\n" +
                           "    private TaskDAO taskDAO = new TaskDAO();\n" +
                           "    private WorkflowEngine engine = new WorkflowEngine(taskDAO);\n" +
                           "    public void addDependency(Scanner scanner) {\n" +
                           "        try {\n" +
                           "            System.out.print(\"Enter Task ID: \"); int taskId = Integer.parseInt(scanner.nextLine());\n" +
                           "            System.out.print(\"Enter Depends-On Task ID: \"); int depId = Integer.parseInt(scanner.nextLine());\n" +
                           "            taskDAO.addTaskDependency(new TaskDependency(taskId, depId));\n" +
                           "            System.out.println(\"Dependency added.\");\n" +
                           "        } catch (Exception e) {\n" +
                           "            System.out.println(\"Error adding dependency: \" + e.getMessage());\n" +
                           "        }\n" +
                           "    }\n" +
                           "    public void runWorkflow() {\n" +
                           "        try {\n" +
                           "            engine.loadDependencies();\n" +
                           "            engine.executeWorkflow();\n" +
                           "            System.out.println(\"Workflow executed successfully.\");\n" +
                           "        } catch (Exception e) {\n" +
                           "            System.out.println(\"Error running workflow: \" + e.getMessage());\n" +
                           "        }\n" +
                           "    }\n" +
                           "}";
        Files.write(Paths.get(wcPath), wcContent.getBytes());
        System.out.println("Done patching DAO, Engine, Controller.");
    }
}
