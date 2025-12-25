package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class koneksi {
    private static Connection conn;

    public static Connection getConnection() {
        if (conn == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/elearning_app",
                    "root",
                    ""
                );
                System.out.println("Koneksi database berhasil!");
            } catch (Exception e) {
                System.out.println("Koneksi gagal: " + e.getMessage());
            } 
        }
        return conn;
    }
}
