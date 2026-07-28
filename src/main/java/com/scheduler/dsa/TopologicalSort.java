package com.scheduler.dsa;

import java.util.*;

public class TopologicalSort {

    public static List<Integer> sort(TaskGraph graph) {
        Map<Integer, List<Integer>> adjList = graph.getAdjList();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int node : adjList.keySet()) {
            inDegree.put(node, 0);
        }

        for (int node : adjList.keySet()) {
            for (int neighbor : adjList.get(node)) {
                inDegree.put(neighbor, inDegree.getOrDefault(neighbor, 0) + 1);
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int node : inDegree.keySet()) {
            if (inDegree.get(node) == 0) {
                queue.add(node);
            }
        }

        List<Integer> sortedOrder = new ArrayList<>();
        while (!queue.isEmpty()) {
            int current = queue.poll();
            sortedOrder.add(current);

            for (int neighbor : adjList.get(current)) {
                inDegree.put(neighbor, inDegree.get(neighbor) - 1);
                if (inDegree.get(neighbor) == 0) {
                    queue.add(neighbor);
                }
            }
        }

        if (sortedOrder.size() != adjList.size()) {
            throw new RuntimeException("Cycle detected in task dependencies!");
        }

        return sortedOrder;
    }
}
