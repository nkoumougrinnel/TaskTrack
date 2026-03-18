package com.tasktrack.dao;

import com.tasktrack.model.Task;

import java.sql.SQLException;
import java.util.List;

public interface TaskDao {
    void addTask(Task task) throws SQLException;
    void removeTask(int id) throws SQLException;
    void updateTask(Task task) throws SQLException;
    Task getTask(int id) throws SQLException;
    List<Task> getAllTask() throws SQLException;
}
