import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/attendance_db";
            String user = "root"; // use your MySQL username
            String password = "shwet@2004"; // use your actual MySQL password

            Connection conn = DriverManager.getConnection(url, user, password);
            return conn;
        } catch (Exception e) {
            System.out.println("❌ Connection failed:");
            e.printStackTrace();
            return null;
        }
    }
}
