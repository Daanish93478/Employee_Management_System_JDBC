import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class HomePage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                HomePage frame = new HomePage();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public HomePage() {
        setTitle("Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 350);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 248, 255));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Employee Management System");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(new Color(30, 64, 175));
        lblTitle.setBounds(110, 15, 300, 30);
        contentPane.add(lblTitle);

        JButton btnFetch = createButton("FETCH EMPLOYEE", 50, 80);
        btnFetch.addActionListener(e -> {
            FETCH fe = new FETCH();
            fe.setVisible(true);
            dispose();
        });
        contentPane.add(btnFetch);

        JButton btnFetchAll = createButton("FETCH ALL EMPLOYEE", 270, 80);
        btnFetchAll.addActionListener(e -> {
            Fetch_All_Employee fae = new Fetch_All_Employee();
            fae.setVisible(true);
            dispose();
        });
        contentPane.add(btnFetchAll);

        JButton btnAdd = createButton("ADD EMPLOYEE", 50, 150);
        btnAdd.addActionListener(e -> {
            Add_employee ad = new Add_employee();
            ad.setVisible(true);
            dispose();
        });
        contentPane.add(btnAdd);

        JButton btnDelete = createButton("DELETE EMPLOYEE", 270, 150);
        btnDelete.addActionListener(e -> {
            Delete_Employee de = new Delete_Employee();
            de.setVisible(true);
            dispose();
        });
        contentPane.add(btnDelete);

        JButton btnUpdate = createButton("UPDATE EMPLOYEE", 160, 215);
        btnUpdate.setBackground(new Color(16, 185, 129));
        btnUpdate.addActionListener(e -> {
            Update_Employee up = new Update_Employee();
            up.setVisible(true);
            dispose();
        });
        contentPane.add(btnUpdate);
    }

    // 🔹 Reusable styled button
    private JButton createButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 170, 35);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(59, 130, 246));
        btn.setFocusPainted(false);
        return btn;
    }
}
