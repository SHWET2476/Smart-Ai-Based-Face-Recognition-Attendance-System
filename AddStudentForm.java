import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddStudentForm extends JFrame {
    private int savedRollNo = -1;

    public AddStudentForm() {
        setTitle("Add Student");
        setSize(380, 320);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 120, 25);
        add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(140, 20, 200, 25);
        add(nameField);

        JLabel rollLabel = new JLabel("Roll No:");
        rollLabel.setBounds(20, 60, 120, 25);
        add(rollLabel);

        JTextField rollField = new JTextField();
        rollField.setBounds(140, 60, 200, 25);
        add(rollField);

        JButton addBtn = new JButton("Add Student");
        addBtn.setBounds(20, 120, 140, 35);
        add(addBtn);

        JButton captureBtn = new JButton("Capture Face");
        captureBtn.setBounds(180, 120, 160, 35);
        captureBtn.setEnabled(false);
        add(captureBtn);

        // ✅ SAVE STUDENT DATA
        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String rollText = rollField.getText().trim();

            if (name.isEmpty() || rollText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠ Please fill all fields");
                return;
            }

            try {
                int roll = Integer.parseInt(rollText);

                Connection conn = DBConnection.getConnection();
                String sql = "INSERT INTO students (name, roll_no) VALUES (?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, name);
                ps.setInt(2, roll);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    savedRollNo = roll;
                    JOptionPane.showMessageDialog(this, "✅ Student added!");
                    captureBtn.setEnabled(true);
                }

                conn.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
            }
        });

        // ✅ RUN PYTHON TO CAPTURE FACE
        captureBtn.addActionListener(e -> {
            if (savedRollNo != -1) {
                try {
                    ProcessBuilder pb = new ProcessBuilder("py", "-3.11", "python_scripts\\capture_faces.py", String.valueOf(savedRollNo));
                    pb.inheritIO();
                    pb.start();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "❌ Error starting face capture: " + ex.getMessage());
                }
            }
        });

        setVisible(true);
    }
}
