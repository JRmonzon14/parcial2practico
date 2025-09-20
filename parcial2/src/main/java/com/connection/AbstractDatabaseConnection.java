package com.database.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DevelopmentConnection implements DatabaseConnection {
    private Connection connection;
    private static final String URL = "jdbc:mariadb://dev-db:3306/development";
    private static final String USER = "dev_user";
    private static final String PASSWORD = "dev_password";

    @Override
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }

    @Override
    public void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    @Override
    public boolean testConnection() throws SQLException {
        return getConnection().isValid(5);
    }
}
