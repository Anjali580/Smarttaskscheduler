package com.scheduler.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;
    private static final String URL = "jdbc:sqlite:scheduler.db";

    private DatabaseManager() {
        try {
            connection = DriverManager.getConnection(URL);
            initializeTables();
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    private void initializeTables() {
        String createUsersTable = "CREATE TABLE IF NOT EXISTS Users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL" +
                ");";

        String createCategoriesTable = "CREATE TABLE IF NOT EXISTS Categories (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT UNIQUE NOT NULL" +
                ");";

        String createTasksTable = "CREATE TABLE IF NOT EXISTS Tasks (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "description TEXT, " +
                "categoryId INTEGER, " +
                "dueDate TEXT, " +
                "priority INTEGER DEFAULT 0, " +
                "status TEXT DEFAULT 'PENDING', " +
                "isRecurring BOOLEAN DEFAULT 0, " +
                "cronExpression TEXT, " +
                "FOREIGN KEY(categoryId) REFERENCES Categories(id)" +
                ");";

        String createTaskDependenciesTable = "CREATE TABLE IF NOT EXISTS TaskDependencies (" +
                "taskId INTEGER, " +
                "dependsOnTaskId INTEGER, " +
                "PRIMARY KEY(taskId, dependsOnTaskId), " +
                "FOREIGN KEY(taskId) REFERENCES Tasks(id), " +
                "FOREIGN KEY(dependsOnTaskId) REFERENCES Tasks(id)" +
                ");";

        String createNotificationsTable = "CREATE TABLE IF NOT EXISTS Notifications (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "taskId INTEGER, " +
                "message TEXT, " +
                "scheduledTime TEXT, " +
                "status TEXT DEFAULT 'PENDING', " +
                "FOREIGN KEY(taskId) REFERENCES Tasks(id)" +
                ");";

        String createActivityLogsTable = "CREATE TABLE IF NOT EXISTS ActivityLogs (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "action TEXT NOT NULL, " +
                "timestamp TEXT NOT NULL, " +
                "details TEXT" +
                ");";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createUsersTable);
            stmt.execute(createCategoriesTable);
            stmt.execute(createTasksTable);
            stmt.execute(createTaskDependenciesTable);
            stmt.execute(createNotificationsTable);
            stmt.execute(createActivityLogsTable);
            System.out.println("Database tables initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Failed to initialize tables: " + e.getMessage());
        }
    }
}
