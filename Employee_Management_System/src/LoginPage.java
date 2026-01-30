import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JOptionPane;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginPage extends JFrame {

    private JPanel contentPane;
    private JTextField txtUser;
    private JPasswordField txtPass;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
            	LoginPage frame = new LoginPage();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public LoginPage() {
        setTitle("Login - Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 248, 255));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel title = new JLabel("Administrator Login");
        title.setBounds(120, 20, 250, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(30, 64, 175));
        contentPane.add(title);

        JLabel lblUser = new JLabel("Username");
        lblUser.setBounds(70, 80, 100, 25);
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPane.add(lblUser);

        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(70, 120, 100, 25);
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPane.add(lblPass);

        txtUser = new JTextField();
        txtUser.setBounds(180, 80, 180, 28);
        contentPane.add(txtUser);

        txtPass = new JPasswordField();
        txtPass.setBounds(180, 120, 180, 28);
        contentPane.add(txtPass);

        JButton btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(160, 180, 120, 30);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLogin.setBackground(new Color(34, 197, 94));
        btnLogin.setForeground(Color.WHITE);
        contentPane.add(btnLogin);

        // 🔐 LOGIN LOGIC
        btnLogin.addActionListener(e -> {
            String username = txtUser.getText();
            String password = String.valueOf(txtPass.getPassword());

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/compeny",
                        "root",
                        "Danish@1234");

                String sql = "SELECT * FROM users WHERE username=? AND password=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "✅ Login Successful!");
                    new HomePage().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "❌ Invalid Username or Password",
                            "Login Failed",
                            JOptionPane.ERROR_MESSAGE);
                }

                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}

