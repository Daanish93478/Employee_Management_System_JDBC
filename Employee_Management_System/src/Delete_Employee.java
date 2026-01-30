import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class Delete_Employee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Delete_Employee frame = new Delete_Employee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Delete_Employee() {
        setTitle("Delete Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 248, 255));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel title = new JLabel("Delete Employee");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(220, 38, 38));
        title.setBounds(140, 10, 200, 30);
        contentPane.add(title);

        JLabel lblId = new JLabel("Employee ID");
        lblId.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblId.setBounds(50, 80, 120, 25);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setFont(new Font("Segoe UI", Font.BOLD, 13));
        txtId.setBackground(new Color(229, 231, 235));
        txtId.setBounds(180, 80, 180, 28);
        contentPane.add(txtId);

        JButton btnDelete = new JButton("DELETE");
        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnDelete.setBackground(new Color(220, 38, 38));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFocusPainted(false);
        btnDelete.setBounds(150, 150, 140, 30);
        contentPane.add(btnDelete);

        JButton btnBack = new JButton("BACK");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBack.setBackground(new Color(107, 114, 128));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBounds(310, 220, 100, 30);
        contentPane.add(btnBack);

        // 🔹 DELETE ACTION
        btnDelete.addActionListener(e -> {
            int id = Integer.parseInt(txtId.getText());
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/compeny?user=root&password=Danish@1234");
                PreparedStatement ps = con.prepareStatement("DELETE FROM employee WHERE id = ?");
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(null, "✅ Employee Deleted Successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Employee Not Found!");
                }
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // 🔙 BACK ACTION
        btnBack.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });
    }
}
