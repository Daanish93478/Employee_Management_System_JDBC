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
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;

public class FETCH extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField id;
    private JTextArea res;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FETCH frame = new FETCH();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FETCH() {
        setTitle("Display Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 330);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 248, 255));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel title = new JLabel("Display Employee Details");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(30, 64, 175));
        title.setBounds(140, 10, 260, 30);
        contentPane.add(title);

        JLabel lblId = new JLabel("Employee ID");
        lblId.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblId.setBounds(50, 60, 120, 25);
        contentPane.add(lblId);

        id = new JTextField();
        id.setFont(new Font("Segoe UI", Font.BOLD, 13));
        id.setBounds(180, 60, 150, 28);
        contentPane.add(id);

        JButton search = new JButton("SEARCH");
        search.setFont(new Font("Segoe UI", Font.BOLD, 13));
        search.setBackground(new Color(59, 130, 246));
        search.setForeground(Color.WHITE);
        search.setFocusPainted(false);
        search.setBounds(350, 60, 100, 28);
        contentPane.add(search);

        res = new JTextArea();
        res.setFont(new Font("Consolas", Font.PLAIN, 13));
        res.setBackground(new Color(229, 231, 235));
        res.setBounds(50, 110, 400, 110);
        res.setEditable(false);
        contentPane.add(res);

        JButton back = new JButton("BACK");
        back.setFont(new Font("Segoe UI", Font.BOLD, 12));
        back.setBackground(new Color(107, 114, 128));
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.setBounds(200, 240, 100, 28);
        contentPane.add(back);

        // 🔍 SEARCH LOGIC (UNCHANGED)
        search.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int inid = Integer.parseInt(id.getText());
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/compeny", 
                            "root", 
                            "Danish@1234");

                    PreparedStatement st = con.prepareStatement(
                            "select * from Employee where id = ?");
                    st.setInt(1, inid);

                    ResultSet rows = st.executeQuery();

                    if (rows.next()) {
                        res.setText(
                                "ID      : " + rows.getInt(1) + "\n" +
                                "Name    : " + rows.getString(2) + "\n" +
                                "Gender  : " + rows.getString(3) + "\n" +
                                "Salary  : " + rows.getInt(4)
                        );
                        JOptionPane.showMessageDialog(null, "🔍 Employee Found!");
                    } else {
                        res.setText("🔍 Employee Not Found!");
                        JOptionPane.showMessageDialog(null, "🔍 Employee Not Found!");
                    }

                    con.close();
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
                id.setText("");
            }
        });

        // 🔙 BACK BUTTON
        back.addActionListener(e -> {
            HomePage hp = new HomePage();
            hp.setVisible(true);
            dispose();
        });
    }
}
