import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainGUI extends JFrame {

    public MainGUI() {
        setTitle("Attendance Management System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new java.awt.GridLayout(4, 1, 10, 10)); // 4 rows, 1 column, 10px gap


        JButton addStudentBtn = new JButton("➕ Add Student");
        addStudentBtn.setBounds(100, 30, 200, 40);
        add(addStudentBtn);

        JButton markAttendanceBtn = new JButton("📅 Mark Attendance");
        markAttendanceBtn.setBounds(100, 90, 200, 40);
        add(markAttendanceBtn);

        JButton viewAttendanceBtn = new JButton("📋 View Attendance");
        viewAttendanceBtn.setBounds(100, 150, 200, 40);
        add(viewAttendanceBtn);

        JButton percentBtn = new JButton("📊 View %");
        percentBtn.setBounds(100, 210, 200, 40);
        add(percentBtn);

        java.awt.Font font = new java.awt.Font("Arial", java.awt.Font.BOLD, 16);
        getContentPane().setBackground(new java.awt.Color(245, 250, 255));

        addStudentBtn.setFont(font);
        markAttendanceBtn.setFont(font);
        viewAttendanceBtn.setFont(font);
        percentBtn.setFont(font);



        // 🧩 Add action listeners (next step will define these screens)
        addStudentBtn.addActionListener(e -> new AddStudentForm());
        markAttendanceBtn.addActionListener(e -> new MarkAttendanceForm());
        viewAttendanceBtn.addActionListener(e -> new ViewAttendanceForm());
        percentBtn.addActionListener(e -> new AttendancePercentageForm());
        setVisible(true);
    }

    public static void main(String[] args) {
        new MainGUI();
    }
}
