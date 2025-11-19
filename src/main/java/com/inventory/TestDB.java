package com.inventory;

import java.sql.Connection;
import java.sql.SQLException;

import com.inventory.util.DatabaseUtil;

public class TestDB {

  public static void main(String[] args) {
    try {
      DatabaseUtil.initializeDatabase();
      System.out.println("Database initialized successfully.");

      try (Connection connection = DatabaseUtil.getConnection()) {
        if (connection != null && !connection.isClosed()) {
          System.out.println("Connection test succeeded.");
        } else {
          System.out.println("Connection test failed: connection is null or closed.");
        }
      }
    } catch (SQLException e) {
      System.err.println("Database connection failed:");
      e.printStackTrace();
    }
  }
}
