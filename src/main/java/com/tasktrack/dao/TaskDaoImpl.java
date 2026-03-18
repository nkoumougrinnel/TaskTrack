package com.tasktrack.dao;

import com.tasktrack.model.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDaoImpl implements TaskDao{

    @Override
    public void addTask(Task task) throws SQLException {
        String sql = "INSERT INTO task(title, description, done) VALUES(?,?,?)";
        try(Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setBoolean(3, task.getDone());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                task.setId(id);
            }
        }
    }

    @Override
    public void removeTask(int id) throws SQLException{
        String sql = "DELETE FROM task WHERE id = " + id;
        try(Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }

    @Override
    public void updateTask(Task task) throws SQLException{
        String sql = "UPDATE task SET title = ?, description = ?, done = ? WHERE id = "+ task.getId();
        try(Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setBoolean(3, task.getDone());
            ps.executeUpdate();
        }
    }

    @Override
    public Task getTask(int id) throws SQLException{
        String sql = "SELECT title, description, done FROM task WHERE id = "+ id;
        try(Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String title = rs.getString(1);
                String description = rs.getString(2);
                boolean done = rs.getBoolean(3);
                return new Task(id, title, description, done);
            }
        }
        return null;
    }

    @Override
    public List<Task> getAllTask() throws SQLException{
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM task";
        try(Connection conn = DatabaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt(1);
                String title = rs.getString(2);
                String description = rs.getString(3);
                boolean done = rs.getBoolean(4);
                tasks.add(new Task(id, title, description, done));
            }
        }
        return tasks;
    }
}
