package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection dbConnection;
    private Connection connection;

    // Database configuration constants
    private static final String URL = "jdbc:mysql://localhost:3306/gearrent_pro";
    private static final String USER = "root";
    private static final String PASSWORD = "1234567";

    /**
     * Private constructor to prevent external instantiation.
     * Loads the MySQL Driver and establishes the initial connection.
     */
    private DBConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Ensure the JAR is in the classpath.", e);
        }
    }

    /**
     * Singleton getInstance method.
     * FIXED: Synchronized to prevent multiple connections during simultaneous DAO calls.
     */
    public static synchronized DBConnection getInstance() throws SQLException {
        if (dbConnection == null || dbConnection.getConnection().isClosed()) {
            dbConnection = new DBConnection();
        }
        return dbConnection;
    }

    /**
     * Returns the active SQL Connection.
     */
    public Connection getConnection() {
        return connection;
    }

    /**
     * Helper to check if connection is active without throwing checked exceptions in logic.
     */
    public static boolean isConnected() {
        try {
            return dbConnection != null && !dbConnection.getConnection().isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}