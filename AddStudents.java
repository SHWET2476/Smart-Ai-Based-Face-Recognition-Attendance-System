import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddStudents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO students (name, roll_no) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, roll);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Student added successfully!");
            } else {
                System.out.println("⚠️ Student not added.");
            }

            conn.close();
        } catch (Exception e) {
            System.out.println("❌ Error while adding student:");
            e.printStackTrace();
        }
    }
}

