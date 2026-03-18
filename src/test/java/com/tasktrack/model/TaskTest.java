package com.tasktrack.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    @Test
    void testConstructor(){
        Task task = new Task(1, "Devoirs", "Les devoirs de POO", false);

        assertEquals(1, task.getId());
        assertEquals("Devoirs", task.getTitle());
        assertFalse(task.getDone(), "La tache n'a pas encore été effectuée");
    }
}
