package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDB {

    private static final String URL      = "jdbc:mysql://localhost:3306/library";
    private static final String USER     = "root";
    private static final String PASSWORD = "root";

    public static Connection connect() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conn;
    }
}
