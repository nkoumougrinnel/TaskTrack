package com.tasktrack.dao;

import com.tasktrack.model.Task;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskDaoImplTest {
    @Test
    void testAddTask() {
        Task task = new Task(1, "Devoirs", "Les devoirs de POO", false);
        TaskDaoImpl dao = new TaskDaoImpl();

        assertDoesNotThrow(() -> dao.addTask(task));
    }
}
