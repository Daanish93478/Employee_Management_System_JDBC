import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;

public class Update_Employee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtGender;
    private JTextField txtSalary;
    private int employeeId;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Update_Employee frame = new Update_Employee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Update_Employee() {
        setTitle("Update Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 350);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 248, 255));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel title = new JLabel("Update Employee Details");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(30, 64, 175));
        title.setBounds(140, 10, 300, 30);
        contentPane.add(title);

        JLabel lblId = new JLabel("Employee ID");
        JLabel lblName = new JLabel("Name");
        JLabel lblGender = new JLabel("Gender");
        JLabel lblSalary = new JLabel("Salary");

        JLabel[] labels = { lblId, lblName, lblGender, lblSalary };
        int y = 60;
        for (JLabel lbl : labels) {
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lbl.setBounds(50, y, 120, 25);
            contentPane.add(lbl);
            y += 50;
        }

        txtId = new JTextField();
        txtName = new JTextField();
        txtGender = new JTextField();
        txtSalary = new JTextField();

        JTextField[] fields = { txtId, txtName, txtGender, txtSalary };
        y = 60;
        for (JTextField tf : fields) {
            tf.setFont(new Font("Segoe UI", Font.BOLD, 13));
            tf.setBackground(new Color(229, 231, 235));
            tf.setBounds(180, y, 220, 28);
            contentPane.add(tf);
            y += 50;
        }

        JButton btnFetch = new JButton("FETCH");
        btnFetch.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnFetch.setBackground(new Color(59, 130, 246));
        btnFetch.setForeground(Color.WHITE);
        btnFetch.setFocusPainted(false);
        btnFetch.setBounds(406, 60, 80, 28);
        contentPane.add(btnFetch);

        JButton btnUpdate = new JButton("UPDATE");
        btnUpdate.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnUpdate.setBackground(new Color(34, 197, 94));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFocusPainted(false);
        btnUpdate.setBounds(180, 270, 120, 30);
        contentPane.add(btnUpdate);

        JButton btnBack = new JButton("BACK");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBack.setBackground(new Color(107, 114, 128));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBounds(330, 270, 100, 30);
        contentPane.add(btnBack);

        // 🔹 FETCH ACTION
        btnFetch.addActionListener(e -> {
            employeeId = Integer.parseInt(txtId.getText());
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/compeny?user=root&password=Danish@1234");
                String sql = "SELECT * FROM employee WHERE id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, employeeId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    txtName.setText(rs.getString(2));
                    txtGender.setText(rs.getString(3));
                    txtSalary.setText(String.valueOf(rs.getInt(4)));
                    JOptionPane.showMessageDialog(null, "Update which field you want...!");
                }
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // 🔹 UPDATE ACTION
        btnUpdate.addActionListener(e -> {
            String name = txtName.getText();
            String gender = txtGender.getText();
            int salary = Integer.parseInt(txtSalary.getText());
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/compeny?user=root&password=Danish@1234");
                String sql = "UPDATE employee SET name = ?, gender = ?, salary = ? WHERE id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, name);
                ps.setString(2, gender);
                ps.setInt(3, salary);
                ps.setInt(4, employeeId);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(null, "✅ Employee Updated Successfully!");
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
