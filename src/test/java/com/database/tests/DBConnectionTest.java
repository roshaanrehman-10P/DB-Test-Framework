package com.database.tests;

import com.database.utils.DBConnection;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionTest {

    @BeforeSuite
    public void testDatabaseConnection() {
        try (Connection conn = DBConnection.getConnection()) {
            Assert.assertNotNull(conn, "Connection to AWS RDS failed!");
            System.out.println("Successfully connected to AWS RDS MySQL!");
        } catch (SQLException e) {
            Assert.fail("Database connection failed: " + e.getMessage());
        }
    }
}
