import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MarkAttendanceForm extends JFrame {

    public MarkAttendanceForm() {
        setTitle("Mark Attendance");
        setSize(380, 330);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel rollLabel = new JLabel("Roll No:");
        rollLabel.setBounds(30, 30, 80, 25);
        add(rollLabel);

        JTextField rollField = new JTextField();
        rollField.setBounds(120, 30, 160, 25);
        add(rollField);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(30, 70, 80, 25);
        add(statusLabel);

        String[] statusOptions = {"Present", "Absent"};
        JComboBox<String> statusBox = new JComboBox<>(statusOptions);
        statusBox.setBounds(120, 70, 160, 25);
        add(statusBox);

        JButton faceRecBtn = new JButton("Start Face Recognition");
        faceRecBtn.setBounds(70, 110, 220, 30);
        add(faceRecBtn);

        // ✅ New Train Model Button
        JButton trainBtn = new JButton("Train Model");
        trainBtn.setBounds(70, 160, 220, 30);
        add(trainBtn);

        JButton markBtn = new JButton("Mark");
        markBtn.setBounds(120, 210, 120, 30);
        add(markBtn);

        // ✅ AUTOMATIC ATTENDANCE USING FACE
        faceRecBtn.addActionListener(e -> {
            try {
                ProcessBuilder pb = new ProcessBuilder("py", "-3.11", "python_scripts\\recognize_face.py");
                pb.redirectErrorStream(true);
                Process process = pb.start();

                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String rollNoFromPython = reader.readLine();

                if (rollNoFromPython != null && !rollNoFromPython.trim().isEmpty()) {
                    int roll = Integer.parseInt(rollNoFromPython.trim());
                    LocalDate today = LocalDate.now();

                    Connection conn = DBConnection.getConnection();
                    String sql = "INSERT INTO attendance (roll_no, date, status) VALUES (?, ?, 'Present')";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setInt(1, roll);
                    ps.setDate(2, java.sql.Date.valueOf(today));
                    ps.executeUpdate();
                    conn.close();

                    JOptionPane.showMessageDialog(this, "✅ Attendance Automatically Marked for Roll No: " + roll);
                } else {
                    JOptionPane.showMessageDialog(this, "⚠ Face not recognized. Try again.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
            }
        });

        // ✅ TRAIN MODEL BUTTON
        trainBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Training model... please wait");
            try {
                ProcessBuilder pb = new ProcessBuilder("py", "-3.11", "python_scripts\\train_model.py");
                pb.redirectErrorStream(true);
                Process process = pb.start();
                process.waitFor(); // wait until training completes
                JOptionPane.showMessageDialog(this, "Model trained successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Error while training model: " + ex.getMessage());
            }
        });

        // ✅ MANUAL BACKUP MARKING
        markBtn.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                String status = (String) statusBox.getSelectedItem();
                LocalDate today = LocalDate.now();

                Connection conn = DBConnection.getConnection();
                String sql = "INSERT INTO attendance (roll_no, date, status) VALUES (?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, roll);
                ps.setDate(2, java.sql.Date.valueOf(today));
                ps.setString(3, status);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "✅ Attendance marked: " + status + " for Roll No: " + roll);
                    rollField.setText("");
                    statusBox.setSelectedIndex(0);
                }

                conn.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}
