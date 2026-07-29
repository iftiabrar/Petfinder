package Frame;
import Class.Conn;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class Admin extends JFrame implements ActionListener
{
    private JPanel panel, panel2;
    private JTextField t1;
    private JPasswordField p1;
    private JButton b1, b2, b3;
    private JLabel l1, l2, l3, l4, l5, l6, l7;
    private Color c1, c2, c3;
	private ImageIcon img;

    // Constructor
    public Admin()
    {
        super ("PetFinder");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        c1 = new Color (200, 191, 231);
        c2 = new Color (88, 19, 94);
        c3 = new Color (130, 75, 135);

        panel2 = new JPanel();
        panel2.setLayout(null);
        panel2.setBounds (0, 0, 400, 500);
        panel2.setBackground (c3);

        panel = new JPanel();
        panel.setLayout (null);
        panel.setBounds (400, 0, 400, 500);
        panel.setBackground (c1);

        l1 = new JLabel ("Username: ");
        l1.setBounds (20,150,80, 30);
        panel.add(l1);

        t1 = new JTextField();
        t1.setBounds (140,150,200,25);
        panel.add(t1);

        l2 = new JLabel ("Password: ");
        l2.setBounds (20,210,80, 30);
        panel.add(l2);

        p1 = new JPasswordField ();
        p1.setBounds (140, 210, 200, 25);
        panel.add(p1);

        l3 = new JLabel ("Admin login!");
        l3.setBackground(c2);
        l3.setBounds (125, 50, 380, 100);
        l3.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
        panel.add(l3);

        b1 = new JButton ("Login");
        b1.setBounds (150, 260, 100, 35);
        b1.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
        b1.setBackground (c3);
        b1.addActionListener(this);
        panel.add(b1);

        l4 = new JLabel ("Not an Admin?");
        l4.setBackground(c2);
        l4.setBounds (110, 50, 380, 100);
        l4.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
        panel2.add(l4);

        l5 = new JLabel ("Create an account by signing up");
        l5.setBounds (115, 83, 380,100);
        panel2.add(l5);

        b2 = new JButton ("Sign up");
        b2.setBounds (150, 155, 100, 35);
        b2.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
        b2.setBackground (c1);
        b2.addActionListener(this);
        panel2.add(b2);

        l6 = new JLabel ("Already have an account?");
        l6.setBounds (45, 190, 380,100);
        l6.setFont (new Font ("Comic Sans MS" , Font.BOLD, 25));
        panel2.add(l6);

        b3 = new JButton ("Sign in");
        b3.setBounds (150, 270, 100, 35);
        b3.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
        b3.setBackground (c1);
        b3.addActionListener(this);
        panel2.add(b3);

        l7 = new JLabel ("Sign in with username and password");
        l7.setBounds (100, 275, 380,100);
        panel2.add(l7);

        // Image Label
        img = new ImageIcon("Image/petfinder.png");
        JLabel imgLabel = new JLabel(img); 
        imgLabel.setBounds(270, 15, 100, 29);
        panel.add(imgLabel);

        this.add(panel);
        this.add(panel2);
        this.setVisible(true);
        this.setSize (800,500);
        this.setLocationRelativeTo(null);

        // The connection is opened per login attempt in authenticateAdmin() rather
        // than being held open here. Opening it in the constructor meant that if the
        // database was unreachable the field stayed null and the Login button threw
        // a NullPointerException instead of reporting the problem.
    }

    public void actionPerformed (ActionEvent ae)
    {
        if (ae.getSource() == b2)
        {
            Page1 p1 = new Page1();
            p1.setVisible (true);
            this.setVisible (false);
        }

        else if (ae.getSource() == b3)
        {
            Signin s = new Signin();
            s.setVisible (true);
            this.setVisible (false);
        }
        else if (ae.getSource() == b1)
        {
            String username = t1.getText();
            String password = new String(p1.getPassword());

            if (authenticateAdmin(username, password))
            {
                UserData ud = new UserData();
                ud.setVisible(true);
                this.setVisible(false);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Invalid information");
            }
        }
    }

    // Method to authenticate admin using the database
    // Method to authenticate admin using the 'admin' table
private boolean authenticateAdmin(String username, String password)
{
    // Assuming you're checking if the user is an admin by their credentials
    // You might want to adjust this if there's a specific role column or similar
    String query = "SELECT username FROM admin WHERE username = ? AND password = ?";

    try (Connection conn = Conn.open();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, username);
        stmt.setString(2, password);

        try (ResultSet rs = stmt.executeQuery()) {
            // If a row comes back the credentials are valid
            return rs.next();
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, Conn.explain(e), "Could not reach the database", JOptionPane.ERROR_MESSAGE);
    }
    return false;  // Return false if no matching admin found
}


   
}
