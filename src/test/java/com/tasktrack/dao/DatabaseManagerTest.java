package com.tasktrack.dao;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseManagerTest {

    @Test
    void testConnectionNotNull() throws SQLException {
        try(Connection conn = DatabaseManager.getConnection()){
            assertNotNull(conn, "La connection ne doit pas être nulle");
        }catch (SQLException e){
            fail("La connexion à la base a échoué :"+ e.getMessage());
        }
    }

    @Test
    void testInitDatabase() throws SQLException{
        DatabaseManager.initDatabase();
    }
}
