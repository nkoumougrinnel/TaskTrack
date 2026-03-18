package com.tasktrack.controller;

import com.tasktrack.dao.TaskDaoImpl;
import com.tasktrack.model.Task;

import java.sql.SQLException;
import java.util.List;

public class TaskController {
    private final TaskDaoImpl dao;

    public TaskController() {
        dao = new TaskDaoImpl();
    }

    public void addTask(Task task) {
        try {
            dao.addTask(task);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void removeTask(int id) {
        try {
            dao.removeTask(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateTask(Task task) {
        try {
            dao.updateTask(task);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Task getTask(int id) {
        try {
            return dao.getTask(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Task> getAllTasks() {
        try {
            return dao.getAllTask();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
