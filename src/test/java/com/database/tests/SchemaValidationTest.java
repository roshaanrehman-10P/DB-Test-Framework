package com.database.tests;

import com.database.utils.DBConnection;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SchemaValidationTest {

    @BeforeTest
    public void setUp() {
        System.out.println("Starting Schena Validation Tests...");
    }

    @Test
    public void testUsersTableExists() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SHOW TABLES LIKE 'users';")) {

            Assert.assertTrue(rs.next(), "Table 'users' does not exist in the database!");
            System.out.println("Table 'users' exists!");
        } catch (SQLException e) {
            Assert.fail("Database query failed: " + e.getMessage());
        }
    }

    @Test
    public void testUsersTableColumns() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SHOW COLUMNS FROM users;")) {

            boolean hasId = false, hasName = false, hasEmail = false;

            while (rs.next()) {
                String columnName = rs.getString("Field");
                if ("id".equals(columnName)) hasId = true;
                if ("name".equals(columnName)) hasName = true;
                if ("email".equals(columnName)) hasEmail = true;
            }

            Assert.assertTrue(hasId && hasName && hasEmail, "'users' table does not have expected columns!");
            System.out.println("'users' table has expected columns (id, name, email)!");
        } catch (SQLException e) {
            Assert.fail("Database query failed: " + e.getMessage());
        }
    }

    @AfterTest
    public void tearDown() {
        System.out.println("Schema Validation Tests Completed!");
    }
}
