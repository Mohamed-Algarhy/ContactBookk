package com.contactbook.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class DatabaseConnection {

    private static final DatabaseConnection INSTANCE = new DatabaseConnection();

    private static final String URL = "jdbc:sqlite:ContactBook.db";

    private Connection connection;

    private DatabaseConnection() {
    }

    public static DatabaseConnection getInstance() {
        return INSTANCE;
    }

    public synchronized Connection getConnection() throws SQLException {

        if (connection == null || connection.isClosed()) {

            connection = DriverManager.getConnection(URL);

            try (Statement statement = connection.createStatement()) {

                statement.execute("PRAGMA foreign_keys = ON");
                statement.execute("PRAGMA busy_timeout = 5000");

                statement.execute("""
                    CREATE TABLE IF NOT EXISTS Contacts (
                        ContactId INTEGER PRIMARY KEY AUTOINCREMENT,
                        FullName TEXT NOT NULL,
                        Phone TEXT,
                        Email TEXT,
                        Category TEXT,
                        ContactType TEXT NOT NULL,
                        IsFavorite INTEGER NOT NULL DEFAULT 0
                    )
                """);
            }
        }

        return connection;
    }

    public synchronized void close() {

        if (connection != null) {

            try {
                connection.close();
                connection = null;

            } catch (SQLException ex) {
                System.err.println("Could not close database connection: " + ex.getMessage());
            }
        }
    }
}