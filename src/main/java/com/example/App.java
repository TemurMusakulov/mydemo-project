package com.example;

public class App {
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();

        taskManager.addTask("Learn Gradle");
        taskManager.addTask("Create CI/CD pipeline");
        taskManager.addTask("Build Docker image");
        taskManager.addTask("Deploy application");

        taskManager.printTasks();
    }
}
