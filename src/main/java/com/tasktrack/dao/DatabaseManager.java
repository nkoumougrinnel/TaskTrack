package com.tasktrack.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String URL = "jdbc:h2:./tasktrack";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private DatabaseManager(){}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initDatabase() throws SQLException{
        String sql = "CREATE TABLE IF NOT EXISTS task(" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "title VARCHAR(255) NOT NULL, " +
                "description VARCHAR(500), " +
                "done BOOLEAN DEFAULT FALSE)";
        try(Connection conn = getConnection(); Statement stmt = conn.createStatement()){
            stmt.executeUpdate(sql);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
