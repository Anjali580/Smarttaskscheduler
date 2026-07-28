package com.scheduler.dsa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Trie {
    private class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEndOfWord = false;
        List<Integer> taskIds = new ArrayList<>(); // Store task IDs associated with this word
    }

    private final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word, int taskId) {
        TrieNode current = root;
        for (char ch : word.toLowerCase().toCharArray()) {
            current.children.putIfAbsent(ch, new TrieNode());
            current = current.children.get(ch);
            current.taskIds.add(taskId); // Optional: if you want all taskIds starting with prefix
        }
        current.isEndOfWord = true;
    }

    public List<Integer> searchPrefix(String prefix) {
        TrieNode current = root;
        for (char ch : prefix.toLowerCase().toCharArray()) {
            TrieNode node = current.children.get(ch);
            if (node == null) {
                return new ArrayList<>();
            }
            current = node;
        }
        return current.taskIds;
    }
}
