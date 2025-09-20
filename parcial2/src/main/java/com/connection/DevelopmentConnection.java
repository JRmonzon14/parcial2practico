package com.database.connection;

public class DatabaseConnectionFactory {

    public static DatabaseConnection createConnection(String environment) {
        return switch (environment.toLowerCase()) {
            case "production" -> new ProductionConnection();
            case "development" -> new DevelopmentConnection();
            case "testing" -> new TestingConnection();
            default -> throw new IllegalArgumentException("Entorno no válido: " + environment);
        };
    }

    // Método sobrecargado para usar variable de entorno por defecto
    public static DatabaseConnection createConnection() {
        String env = System.getenv("APP_ENVIRONMENT");
        if (env == null || env.trim().isEmpty()) {
            env = "development"; // Valor por defecto
        }
        return createConnection(env);
    }
}
