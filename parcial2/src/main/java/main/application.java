package com.main;

import com.database.connection.DatabaseConnection;
import com.database.connection.DatabaseConnectionFactory;
import java.sql.SQLException;

public class Application {
    public static void main(String[] args) {
        try {
            // Uso del Factory Method
            DatabaseConnection productionConnection = DatabaseConnectionFactory.createConnection("production");
            DatabaseConnection developmentConnection = DatabaseConnectionFactory.createConnection("development");
            DatabaseConnection testingConnection = DatabaseConnectionFactory.createConnection("testing");

            // Probar conexiones
            System.out.println("Conexión de producción válida: " + productionConnection.testConnection());
            System.out.println("Conexión de desarrollo válida: " + developmentConnection.testConnection());
            System.out.println("Conexión de testing válida: " + testingConnection.testConnection());

            // Cerrar conexiones
            productionConnection.closeConnection();
            developmentConnection.closeConnection();
            testingConnection.closeConnection();

        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Error de configuración: " + e.getMessage());
        }
    }
}