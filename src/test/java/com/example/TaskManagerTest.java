package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerTest {
    @Test
    void shouldAddTask() {
        TaskManager manager = new TaskManager();
        manager.addTask("Learn Gradle");
        assertEquals(1, manager.getTaskCount());
    }

    @Test
    void shouldStoreMultipleTasks() {
        TaskManager manager = new TaskManager();
        manager.addTask("Learn Docker");
        manager.addTask("Learn Kubernetes");
        assertEquals(2, manager.getTaskCount());
    }

    @Test
    void shouldRejectEmptyTask() {
        TaskManager manager = new TaskManager();
        assertThrows(
            IllegalArgumentException.class,
            () -> manager.addTask("")
        );
    }
}
