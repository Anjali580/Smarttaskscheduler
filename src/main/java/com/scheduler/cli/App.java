package com.scheduler.cli;
import com.scheduler.controller.*;
import com.scheduler.db.DatabaseManager;
import com.scheduler.reporting.CSVExporter;
import com.scheduler.reporting.TXTExporter;
import com.scheduler.repository.TaskRepositoryImpl;
import com.scheduler.service.TaskService;
import com.scheduler.notification.NotificationWorker;
import com.scheduler.notification.NotificationQueue;
import com.scheduler.auth.AuthController;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        DatabaseManager.getInstance();
        TaskController taskController = new TaskController(new TaskService(new TaskRepositoryImpl()));
        WorkflowController workflowController = new WorkflowController();
        AnalyticsController analyticsController = new AnalyticsController();
        SearchController searchController = new SearchController();
        CSVExporter csvExporter = new CSVExporter(new TaskRepositoryImpl());
        TXTExporter txtExporter = new TXTExporter(new TaskRepositoryImpl());
        
        NotificationQueue queue = new NotificationQueue();
        NotificationWorker notificationWorker = new NotificationWorker(queue);
        Thread workerThread = new Thread(notificationWorker);
        workerThread.start();
        
        Scanner scanner = new Scanner(System.in);
        AuthController authController = new AuthController();
        if (!authController.authenticate(scanner)) {
            System.out.println("Exiting...");
            notificationWorker.stop();
            System.exit(0);
        }
        
        while(true) {
            System.out.println("\n=================================================");
            System.out.println("   🌟 SMART TASK SCHEDULER & WORKFLOW ENGINE 🌟");
            System.out.println("=================================================");
            System.out.println("1. ➕ Create New Task");
            System.out.println("2. 📋 View All Tasks");
            System.out.println("3. 🔍 Search for a Task");
            System.out.println("4. 🔗 Link Tasks (Set Dependencies)");
            System.out.println("5. 🚀 Auto-Execute Workflow");
            System.out.println("6. 📊 View Productivity Analytics");
            System.out.println("7. 💾 Export Data to CSV");
            System.out.println("8. 📄 Export Data to Text File");
            System.out.println("0. 🚪 Logout & Exit");
            System.out.println("-------------------------------------------------");
            System.out.print("👉 Please select an option: ");
            String opt = scanner.nextLine();
            try {
                System.out.println(); // Add spacing
                switch(opt) {
                    case "1": 
                        System.out.print("Title: "); String t = scanner.nextLine();
                        System.out.print("Desc: "); String d = scanner.nextLine();
                        System.out.print("Priority (1-10): "); int p = Integer.parseInt(scanner.nextLine());
                        System.out.print("Due Date: "); String date = scanner.nextLine();
                        taskController.addTask(t, d, p, date); System.out.println("Added."); break;
                    case "2": taskController.listTasks(); break;
                    case "3": searchController.search(scanner); break;
                    case "4": workflowController.addDependency(scanner); break;
                    case "5": workflowController.runWorkflow(); break;
                    case "6": analyticsController.viewAnalytics(); break;
                    case "7": csvExporter.exportTasks("reports.csv"); break;
                    case "8": txtExporter.exportTasks("reports.txt"); break;
                    case "0": notificationWorker.stop(); System.exit(0); break;
                    default: System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}