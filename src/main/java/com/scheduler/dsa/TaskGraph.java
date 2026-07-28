package com.scheduler.dsa;

import java.util.*;

public class TaskGraph {
    private Map<Integer, List<Integer>> adjList;

    public TaskGraph() {
        this.adjList = new HashMap<>();
    }

    public void addTask(int taskId) {
        adjList.putIfAbsent(taskId, new ArrayList<>());
    }

    public void addDependency(int taskId, int dependsOnTaskId) {
        adjList.putIfAbsent(taskId, new ArrayList<>());
        adjList.putIfAbsent(dependsOnTaskId, new ArrayList<>());
        adjList.get(dependsOnTaskId).add(taskId); // dependsOnTaskId must finish before taskId
    }

    public Map<Integer, List<Integer>> getAdjList() {
        return adjList;
    }
}
