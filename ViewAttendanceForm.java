import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewAttendanceForm extends JFrame {
    private JTable table;
    private DefaultTableModel model;

    public ViewAttendanceForm() {
        setTitle("View & Manage Attendance");
        setSize(600, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new java.awt.BorderLayout());

        String[] columns = {"ID", "Roll No", "Date", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, java.awt.BorderLayout.CENTER);

        // 🎯 Buttons
        JPanel buttonPanel = new JPanel();
        JButton updateBtn = new JButton("✏️ Update Status");
        JButton deleteBtn = new JButton("🗑 Delete Record");
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        add(buttonPanel, java.awt.BorderLayout.SOUTH);

        // 🎯 Load data from database
        loadData();

        // ✏️ Update selected row
        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int id = (int) model.getValueAt(row, 0);
                String currentStatus = (String) model.getValueAt(row, 3);
                String newStatus = (String) JOptionPane.showInputDialog(
                        this,
                        "Change status:",
                        "Update Status",
                        JOptionPane.PLAIN_MESSAGE,
                        null,
                        new String[]{"Present", "Absent"},
                        currentStatus
                );
                if (newStatus != null && !newStatus.equals(currentStatus)) {
                    updateStatus(id, newStatus);
                    model.setValueAt(newStatus, row, 3);
                    JOptionPane.showMessageDialog(this, "✅ Status updated.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Please select a row.");
            }
        });

        // 🗑 Delete selected row
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int id = (int) model.getValueAt(row, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "Delete this record?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    deleteRecord(id);
                    model.removeRow(row);
                    JOptionPane.showMessageDialog(this, "🗑 Record deleted.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Please select a row.");
            }
        });

        setVisible(true);
    }

    private void loadData() {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM attendance ORDER BY date DESC");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                        rs.getInt("id"),
                        rs.getInt("roll_no"),
                        rs.getDate("date").toString(),
                        rs.getString("status")
                };
                model.addRow(row);
            }
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error loading data:\n" + e.getMessage());
        }
    }

    private void updateStatus(int id, String status) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE attendance SET status = ? WHERE id = ?");
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error updating:\n" + e.getMessage());
        }
    }

    private void deleteRecord(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM attendance WHERE id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error deleting:\n" + e.getMessage());
        }
    }
}
