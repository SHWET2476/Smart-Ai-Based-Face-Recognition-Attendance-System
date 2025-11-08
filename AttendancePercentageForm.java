import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AttendancePercentageForm extends JFrame {
    public AttendancePercentageForm() {
        setTitle("Attendance Percentage");
        setSize(300, 180);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel rollLabel = new JLabel("Roll No:");
        rollLabel.setBounds(30, 30, 80, 25);
        add(rollLabel);

        JTextField rollField = new JTextField();
        rollField.setBounds(110, 30, 130, 25);
        add(rollField);

        JButton calcBtn = new JButton("Calculate");
        calcBtn.setBounds(90, 80, 110, 30);
        add(calcBtn);

        calcBtn.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                Connection conn = DBConnection.getConnection();

                String totalQuery = "SELECT COUNT(*) FROM attendance WHERE roll_no = ?";
                String presentQuery = "SELECT COUNT(*) FROM attendance WHERE roll_no = ? AND status = 'Present'";

                PreparedStatement psTotal = conn.prepareStatement(totalQuery);
                psTotal.setInt(1, roll);
                ResultSet rsTotal = psTotal.executeQuery();
                rsTotal.next();
                int total = rsTotal.getInt(1);

                PreparedStatement psPresent = conn.prepareStatement(presentQuery);
                psPresent.setInt(1, roll);
                ResultSet rsPresent = psPresent.executeQuery();
                rsPresent.next();
                int present = rsPresent.getInt(1);

                conn.close();

                if (total == 0) {
                    JOptionPane.showMessageDialog(this, "No records found for Roll No: " + roll);
                } else {
                    double percent = (present * 100.0) / total;
                    JOptionPane.showMessageDialog(this, "✅ Present: " + present + "/" + total + "\n📊 Percentage: " + String.format("%.2f", percent) + "%");
                }

                rollField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}

