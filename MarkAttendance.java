import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.util.Scanner;

public class MarkAttendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student roll number: ");
        int roll = sc.nextInt();

        // Get today’s date
        LocalDate today = LocalDate.now();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO attendance (roll_no, date, status) VALUES (?, ?, 'Present')";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, roll);
            ps.setDate(2, java.sql.Date.valueOf(today));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Attendance marked for roll number: " + roll + " on " + today);
            } else {
                System.out.println("⚠️ Attendance not marked.");
            }

            conn.close();
        } catch (Exception e) {
            System.out.println("❌ Error while marking attendance:");
            e.printStackTrace();
        }
    }
}
