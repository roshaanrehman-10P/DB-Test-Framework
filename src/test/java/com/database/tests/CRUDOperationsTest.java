package com.database.tests;

import com.database.utils.DBConnection;
import org.testng.Assert;
import org.testng.annotations.*;

import java.sql.*;

public class CRUDOperationsTest {

    private static final String INSERT_USER = "INSERT INTO users (name, email) VALUES ('Alice', 'alice@example.com')";
    private static final String SELECT_USER = "SELECT * FROM users WHERE name='Alice'";
    private static final String UPDATE_USER = "UPDATE users SET email='alice_new@example.com' WHERE name='Alice'";
    private static final String DELETE_USER = "DELETE FROM users WHERE name='Alice'";

    @BeforeTest
    public void setUp() {
        System.out.println("Starting CRUD Operations Tests...");
    }

    @Test(priority = 1)
    public void testInsertUser() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            int rowsAffected = stmt.executeUpdate(INSERT_USER);
            Assert.assertEquals(rowsAffected, 1, "Insert operation failed!");
            System.out.println("Insert operation successful!");

        } catch (SQLException e) {
            Assert.fail("Database insert failed: " + e.getMessage());
        }
    }

    @Test(priority = 2, dependsOnMethods = "testInsertUser")
    public void testSelectUser() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_USER)) {

            Assert.assertTrue(rs.next(), "No record found for inserted user!");
            System.out.println("Select operation successful!");

        } catch (SQLException e) {
            Assert.fail("Database select failed: " + e.getMessage());
        }
    }

    @Test(priority = 3, dependsOnMethods = "testSelectUser")
    public void testUpdateUser() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            int rowsAffected = stmt.executeUpdate(UPDATE_USER);
            Assert.assertEquals(rowsAffected, 1, "Update operation failed!");
            System.out.println("Update operation successful!");

        } catch (SQLException e) {
            Assert.fail("Database update failed: " + e.getMessage());
        }
    }

    @Test(priority = 4, dependsOnMethods = "testUpdateUser")
    public void testDeleteUser() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            int rowsAffected = stmt.executeUpdate(DELETE_USER);
            Assert.assertEquals(rowsAffected, 1, "Delete operation failed!");
            System.out.println("Delete operation successful!");

        } catch (SQLException e) {
            Assert.fail("Database delete failed: " + e.getMessage());
        }
    }

    @AfterTest
    public void tearDown() {
        System.out.println("CRUD Operations Tests Completed!");
    }
}
