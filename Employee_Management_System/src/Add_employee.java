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
import java.awt.event.ActionEvent;

public class Add_employee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField n1;
    private JTextField n2;
    private JTextField n3;
    private JTextField n4;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Add_employee frame = new Add_employee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Add_employee() {
        setTitle("Add Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 320);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 248, 255));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel title = new JLabel("Add New Employee");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(30, 64, 175));
        title.setBounds(160, 10, 200, 30);
        contentPane.add(title);

        JLabel lblId = new JLabel("Employee ID");
        JLabel lblName = new JLabel("Name");
        JLabel lblGender = new JLabel("Gender");
        JLabel lblSalary = new JLabel("Salary");

        JLabel[] labels = { lblId, lblName, lblGender, lblSalary };
        int y = 60;

        for (JLabel lbl : labels) {
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lbl.setBounds(80, y, 120, 25);
            contentPane.add(lbl);
            y += 40;
        }

        n1 = new JTextField();
        n2 = new JTextField();
        n3 = new JTextField();
        n4 = new JTextField();

        JTextField[] fields = { n1, n2, n3, n4 };
        y = 60;

        for (JTextField tf : fields) {
            tf.setFont(new Font("Segoe UI", Font.BOLD, 13));
            tf.setBackground(new Color(229, 231, 235));
            tf.setBounds(210, y, 180, 28);
            contentPane.add(tf);
            y += 40;
        }

        JButton insert = new JButton("ADD EMPLOYEE");
        insert.setFont(new Font("Segoe UI", Font.BOLD, 13));
        insert.setBackground(new Color(34, 197, 94));
        insert.setForeground(Color.WHITE);
        insert.setFocusPainted(false);
        insert.setBounds(170, 220, 160, 30);
        contentPane.add(insert);

        JButton back = new JButton("BACK");
        back.setFont(new Font("Segoe UI", Font.BOLD, 12));
        back.setBackground(new Color(107, 114, 128));
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.setBounds(386, 248, 90, 25);
        contentPane.add(back);

        // ✅ SAME INSERT LOGIC (UNCHANGED)
        insert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(n1.getText());
                String name = n2.getText();
                String gender = n3.getText();
                int salary = Integer.parseInt(n4.getText());

                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/compeny",
                            "root",
                            "Danish@1234");

                    PreparedStatement ps =
                            con.prepareStatement("insert into Employee values(?,?,?,?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, gender);
                    ps.setInt(4, salary);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(null,
                                "✅ Employee Added Successfully!");
                    }

                    con.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        back.addActionListener(e -> {
            HomePage hp = new HomePage();
            hp.setVisible(true);
            dispose();
        });
    }
}
