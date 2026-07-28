import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Generator3 {
    public static void main(String[] args) {
        Map<String, String> files = new HashMap<>();

        // Workflow Controller
        files.put("src/main/java/com/scheduler/controller/WorkflowController.java",
            "package com.scheduler.controller;\n" +
            "import com.scheduler.workflow.WorkflowEngine;\n" +
            "import com.scheduler.db.TaskDAO;\n" +
            "import com.scheduler.models.TaskDependency;\n" +
            "import java.sql.SQLException;\n" +
            "import java.util.Scanner;\n" +
            "public class WorkflowController {\n" +
            "    private WorkflowEngine engine = new WorkflowEngine();\n" +
            "    private TaskDAO taskDAO = new TaskDAO();\n" +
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
            "            engine.loadTasksAndDependencies();\n" +
            "            engine.executeWorkflow();\n" +
            "        } catch (Exception e) {\n" +
            "            System.out.println(\"Error running workflow: \" + e.getMessage());\n" +
            "        }\n" +
            "    }\n" +
            "}");

        // Analytics Controller
        files.put("src/main/java/com/scheduler/controller/AnalyticsController.java",
            "package com.scheduler.controller;\n" +
            "import com.scheduler.analytics.AnalyticsService;\n" +
            "import com.scheduler.db.TaskDAO;\n" +
            "import com.scheduler.models.Task;\n" +
            "import java.sql.SQLException;\n" +
            "import java.util.List;\n" +
            "public class AnalyticsController {\n" +
            "    private AnalyticsService service = new AnalyticsService();\n" +
            "    private TaskDAO taskDAO = new TaskDAO();\n" +
            "    public void viewAnalytics() {\n" +
            "        try {\n" +
            "            List<Task> tasks = taskDAO.getAllTasks();\n" +
            "            System.out.println(\"-- Analytics --\");\n" +
            "            System.out.println(\"Completion Rate (Sliding Window): \" + service.calculateCompletionRate(tasks, 7) + \"%\");\n" +
            "            System.out.println(\"Productivity Score: \" + service.calculateProductivityScore(tasks));\n" +
            "        } catch (SQLException e) {\n" +
            "            System.out.println(\"Error loading tasks: \" + e.getMessage());\n" +
            "        }\n" +
            "    }\n" +
            "}");

        // Search Controller
        files.put("src/main/java/com/scheduler/controller/SearchController.java",
            "package com.scheduler.controller;\n" +
            "import com.scheduler.dsa.Trie;\n" +
            "import com.scheduler.dsa.KMP;\n" +
            "import com.scheduler.db.TaskDAO;\n" +
            "import com.scheduler.models.Task;\n" +
            "import java.sql.SQLException;\n" +
            "import java.util.List;\n" +
            "import java.util.Scanner;\n" +
            "public class SearchController {\n" +
            "    private TaskDAO taskDAO = new TaskDAO();\n" +
            "    public void search(Scanner scanner) {\n" +
            "        try {\n" +
            "            List<Task> tasks = taskDAO.getAllTasks();\n" +
            "            System.out.println(\"-- Search Tasks --\");\n" +
            "            System.out.println(\"1. By Prefix (Trie)\\n2. By Keyword in Description (KMP)\");\n" +
            "            System.out.print(\"Select: \");\n" +
            "            String option = scanner.nextLine();\n" +
            "            if (\"1\".equals(option)) {\n" +
            "                Trie trie = new Trie();\n" +
            "                tasks.forEach(t -> trie.insert(t.getTitle().toLowerCase(), t.getId()));\n" +
            "                System.out.print(\"Enter Title Prefix: \");\n" +
            "                String prefix = scanner.nextLine().toLowerCase();\n" +
            "                List<Integer> ids = trie.searchPrefix(prefix);\n" +
            "                if (ids.isEmpty()) System.out.println(\"No tasks found.\");\n" +
            "                else ids.forEach(id -> System.out.println(\"Found Task ID: \" + id));\n" +
            "            } else if (\"2\".equals(option)) {\n" +
            "                System.out.print(\"Enter Keyword: \");\n" +
            "                String kw = scanner.nextLine().toLowerCase();\n" +
            "                boolean found = false;\n" +
            "                for (Task t : tasks) {\n" +
            "                    if (t.getDescription() != null && KMP.search(kw, t.getDescription().toLowerCase())) {\n" +
            "                        System.out.println(\"Found: \" + t.getTitle() + \" (ID: \" + t.getId() + \")\");\n" +
            "                        found = true;\n" +
            "                    }\n" +
            "                }\n" +
            "                if (!found) System.out.println(\"No tasks found.\");\n" +
            "            }\n" +
            "        } catch (SQLException e) {\n" +
            "            System.out.println(\"Search error: \" + e.getMessage());\n" +
            "        }\n" +
            "    }\n" +
            "}");

        // App (CLI)
        files.put("src/main/java/com/scheduler/cli/App.java",
            "package com.scheduler.cli;\n" +
            "import com.scheduler.controller.*;\n" +
            "import com.scheduler.db.DatabaseManager;\n" +
            "import com.scheduler.reporting.CSVExporter;\n" +
            "import com.scheduler.reporting.TXTExporter;\n" +
            "import com.scheduler.repository.TaskRepositoryImpl;\n" +
            "import com.scheduler.service.TaskService;\n" +
            "import com.scheduler.notification.NotificationWorker;\n" +
            "import java.util.Scanner;\n" +
            "public class App {\n" +
            "    public static void main(String[] args) {\n" +
            "        DatabaseManager.getInstance().initialize();\n" +
            "        TaskController taskController = new TaskController(new TaskService(new TaskRepositoryImpl()));\n" +
            "        WorkflowController workflowController = new WorkflowController();\n" +
            "        AnalyticsController analyticsController = new AnalyticsController();\n" +
            "        SearchController searchController = new SearchController();\n" +
            "        CSVExporter csvExporter = new CSVExporter(new TaskRepositoryImpl());\n" +
            "        TXTExporter txtExporter = new TXTExporter(new TaskRepositoryImpl());\n" +
            "        NotificationWorker notificationWorker = new NotificationWorker();\n" +
            "        notificationWorker.start();\n" +
            "        Scanner scanner = new Scanner(System.in);\n" +
            "        while(true) {\n" +
            "            System.out.println(\"\\n--- ENTERPRISE TASK SCHEDULER ---\");\n" +
            "            System.out.println(\"1. Add Task\");\n" +
            "            System.out.println(\"2. List Tasks\");\n" +
            "            System.out.println(\"3. Search Tasks (Trie/KMP)\");\n" +
            "            System.out.println(\"4. Add Task Dependency (Graph)\");\n" +
            "            System.out.println(\"5. Run Workflow Engine (TopoSort)\");\n" +
            "            System.out.println(\"6. View Analytics\");\n" +
            "            System.out.println(\"7. Export CSV\");\n" +
            "            System.out.println(\"8. Export TXT\");\n" +
            "            System.out.println(\"0. Exit\");\n" +
            "            System.out.print(\"Select option: \");\n" +
            "            String opt = scanner.nextLine();\n" +
            "            try {\n" +
            "                switch(opt) {\n" +
            "                    case \"1\": \n" +
            "                        System.out.print(\"Title: \"); String t = scanner.nextLine();\n" +
            "                        System.out.print(\"Desc: \"); String d = scanner.nextLine();\n" +
            "                        System.out.print(\"Priority (1-10): \"); int p = Integer.parseInt(scanner.nextLine());\n" +
            "                        System.out.print(\"Due Date: \"); String date = scanner.nextLine();\n" +
            "                        taskController.addTask(t, d, p, date); System.out.println(\"Added.\"); break;\n" +
            "                    case \"2\": taskController.listTasks(); break;\n" +
            "                    case \"3\": searchController.search(scanner); break;\n" +
            "                    case \"4\": workflowController.addDependency(scanner); break;\n" +
            "                    case \"5\": workflowController.runWorkflow(); break;\n" +
            "                    case \"6\": analyticsController.viewAnalytics(); break;\n" +
            "                    case \"7\": csvExporter.exportTasks(\"reports.csv\"); break;\n" +
            "                    case \"8\": txtExporter.exportTasks(\"reports.txt\"); break;\n" +
            "                    case \"0\": notificationWorker.stopWorker(); System.exit(0); break;\n" +
            "                    default: System.out.println(\"Invalid option.\");\n" +
            "                }\n" +
            "            } catch (Exception e) {\n" +
            "                System.out.println(\"Error: \" + e.getMessage());\n" +
            "            }\n" +
            "        }\n" +
            "    }\n" +
            "}");

        for (Map.Entry<String, String> entry : files.entrySet()) {
            File file = new File(entry.getKey());
            file.getParentFile().mkdirs();
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(entry.getValue());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Rewrote Controllers and App.java!");
    }
}
