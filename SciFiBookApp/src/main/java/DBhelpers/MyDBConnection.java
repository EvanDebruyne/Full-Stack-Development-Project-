package DBhelpers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyDBConnection {

    private static final String URL = "jdbc:mysql://scifi-library.cwvivjjlpf7f.us-east-1.rds.amazonaws.com:3306/scif_library";
    private static final String USER = "mist4630";
    private static final String PASSWORD = "Bonsai2002!!";

    public static Connection getConnection() {
        try {
            System.out.println("✅ Attempting DB connection...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connection SUCCESSFUL.");
            return conn;
        } catch (Exception e) {
            System.out.println("❌ Connection FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
