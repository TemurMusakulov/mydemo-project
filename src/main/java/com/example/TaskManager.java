package com.example;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private final List<String> tasks = new ArrayList<>();

    public void addTask(String task) {
        if (task == null || task.isBlank()) {
            throw new IllegalArgumentException("Task cannot be empty");
        }
        tasks.add(task);
    }

    public int getTaskCount() {
        return tasks.size();
    }

    public List<String> getTasks() {
        return List.copyOf(tasks);
    }

    public void printTasks() {
        System.out.println("Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
}
