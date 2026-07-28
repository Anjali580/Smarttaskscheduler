package com.scheduler.controller;
import com.scheduler.dsa.Trie;
import com.scheduler.dsa.KMP;
import com.scheduler.db.TaskDAO;
import com.scheduler.models.Task;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
public class SearchController {
    private TaskDAO taskDAO = new TaskDAO();
    public void search(Scanner scanner) {
        try {
            List<Task> tasks = taskDAO.getAllTasks();
            System.out.println("-- Search Tasks --");
            System.out.println("1. By Prefix (Trie)\n2. By Keyword in Description (KMP)");
            System.out.print("Select: ");
            String option = scanner.nextLine();
            if ("1".equals(option)) {
                Trie trie = new Trie();
                tasks.forEach(t -> trie.insert(t.getTitle().toLowerCase(), t.getId()));
                System.out.print("Enter Title Prefix: ");
                String prefix = scanner.nextLine().toLowerCase();
                List<Integer> ids = trie.searchPrefix(prefix);
                if (ids.isEmpty()) System.out.println("No tasks found.");
                else ids.forEach(id -> System.out.println("Found Task ID: " + id));
            } else if ("2".equals(option)) {
                System.out.print("Enter Keyword: ");
                String kw = scanner.nextLine().toLowerCase();
                boolean found = false;
                for (Task t : tasks) {
                    if (t.getDescription() != null && KMP.search(kw, t.getDescription().toLowerCase())) {
                        System.out.println("Found: " + t.getTitle() + " (ID: " + t.getId() + ")");
                        found = true;
                    }
                }
                if (!found) System.out.println("No tasks found.");
            }
        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }
    }
}