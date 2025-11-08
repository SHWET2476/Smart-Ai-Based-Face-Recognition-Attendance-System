import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ViewAttendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter roll number to view attendance: ");
        int roll = sc.nextInt();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM attendance WHERE roll_no = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, roll);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n📅 Attendance for Roll No: " + roll);
            System.out.println("-----------------------------");
            boolean found = false;

            while (rs.next()) {
                String date = rs.getString("date");
                String status = rs.getString("status");
                System.out.println("Date: " + date + " | Status: " + status);
                found = true;
            }

            if (!found) {
                System.out.println("❌ No attendance records found.");
            }

            conn.close();
        } catch (Exception e) {
            System.out.println("❌ Error retrieving attendance:");
            e.printStackTrace();
        }
    }
}

