import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;

public class Fetch_All_Employee extends JFrame {

    private JPanel contentPane;
    private JTextPane resultPane;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Fetch_All_Employee frame = new Fetch_All_Employee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Fetch_All_Employee() {
        setTitle("Fetch All Employees");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 350);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 248, 255));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        resultPane = new JTextPane();
        resultPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        resultPane.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultPane);
        scrollPane.setBounds(30, 30, 420, 180);
        contentPane.add(scrollPane);

        JButton btnFetchAll = new JButton("Fetch All Employees");
        btnFetchAll.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnFetchAll.setBackground(new Color(59, 130, 246));
        btnFetchAll.setForeground(Color.WHITE);
        btnFetchAll.setFocusPainted(false);
        btnFetchAll.setBounds(50, 230, 180, 30);
        contentPane.add(btnFetchAll);

        JButton btnBack = new JButton("BACK");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBack.setBackground(new Color(107, 114, 128));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBounds(300, 230, 120, 30);
        contentPane.add(btnBack);

        // 🔹 FETCH ALL ACTION with alternating line colors
        btnFetchAll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resultPane.setText(""); // clear previous
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/compeny?user=root&password=Danish@1234");
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM employee");

                    StyledDocument doc = resultPane.getStyledDocument();
                    SimpleAttributeSet whiteAttr = new SimpleAttributeSet();
                    StyleConstants.setForeground(whiteAttr, Color.WHITE);
                    StyleConstants.setBackground(whiteAttr, Color.DARK_GRAY);

                    SimpleAttributeSet blackAttr = new SimpleAttributeSet();
                    StyleConstants.setForeground(blackAttr, Color.BLACK);
                    StyleConstants.setBackground(blackAttr, Color.LIGHT_GRAY);

                    boolean whiteLine = true;
                    while (rs.next()) {
                        String line = rs.getInt(1) + "  |  " +
                                      rs.getString(2) + "  |  " +
                                      rs.getString(3) + "  |  " +
                                      rs.getInt(4) + "\n";
                        if (whiteLine) {
                            doc.insertString(doc.getLength(), line, whiteAttr);
                        } else {
                            doc.insertString(doc.getLength(), line, blackAttr);
                        }
                        whiteLine = !whiteLine; // toggle for next line
                    }

                    con.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    resultPane.setText("❌ Error fetching data!");
                }
            }
        });

        // 🔙 BACK ACTION
        btnBack.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });
    }
}
