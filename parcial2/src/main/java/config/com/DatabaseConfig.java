package com.database.connection;

import com.database.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class AbstractDatabaseConnection implements DatabaseConnection {
    protected Connection connection;
    protected final String url;
    protected final String username;
    protected final String password;

    protected AbstractDatabaseConnection(String environment) {
        DatabaseConfig.ConnectionConfig config = DatabaseConfig.getConfig(environment);
        this.url = config.getUrl();
        this.username = config.getUsername();
        this.password = config.getPassword();
    }

    @Override
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(url, username, password);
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