package Frame;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import Class.*;
import Class.Conn;
import java.sql.*;


public class Signin extends JFrame implements ActionListener
{
	private JPanel panel, panel2;
	private JTextField t1,t2;;
	private JButton b1,b2,b3;	
	private ImageIcon img;
	private JLabel l1,l2,l3,l4,l5,l6,l7;
	private Color c1,c2,c3;
	private JPasswordField p1;
	
	public Signin()
	{
		super ("PetFinder");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		c1 = new Color (200, 191, 231);
		c2 = new Color (88,19,94);
		c3 = new Color (130,75,135);
		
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
		
		t1 = new JTextField(); //Username box
		t1.setBounds (140,150,200,25);
		
		panel.add(t1);
		
		l2 = new JLabel ("Password: ");
		l2.setBounds (20,210,80, 30);
		panel.add(l2);
		
		p1 = new JPasswordField (); // passBox
		p1.setBounds (140, 210, 200, 25);
		panel.add(p1);
		
		l3 = new JLabel ("Welcome Back!");
		l3.setBackground(c2);
		l3.setBounds (100, 50, 380, 100);
		l3.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
		panel.add(l3);
		
		b1 = new JButton ("Sign in");
		b1.setBounds (150, 260, 100, 35);
		b1.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		b1.setBackground (c3);
		b1.addActionListener(this);
		panel.add(b1);
		
		l4 = new JLabel ("Don'T have an account?");
		l4.setBackground(c2);
		l4.setBounds (55, 80, 380, 100);
		l4.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
		panel2.add(l4);
		
		l5 = new JLabel ("Create an account by signing up");
		l5.setBounds (115, 113, 380,100);
		panel2.add(l5);
		
		b2 = new JButton ("Sign up");
		b2.setBounds (150, 200, 100, 35);
		b2.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		b2.setBackground (c1);
		b2.addActionListener(this);
		panel2.add(b2);
		
		l6 = new JLabel ("Or,");
		l6.setBounds (190, 206, 380,100);
		l6.setFont (new Font ("Comic Sans MS" , Font.BOLD, 11));
		panel2.add(l6);
		
		b3 = new JButton ("Admin");
		b3.setBounds (150, 280, 100, 35);
		b3.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		b3.setBackground (c1);
		b3.addActionListener(this);
		panel2.add(b3);
		
		l7 = new JLabel ("Sign in as an Admin");
		l7.setBounds (145, 287, 380,100);
		panel2.add(l7);
		
		
		
		img = new ImageIcon("Image/petfinder.png");
        JLabel imgLabel = new JLabel(img); 
        imgLabel.setBounds(270, 15, 100, 29);
        panel.add(imgLabel);
		
		
		this.add(panel);
		this.add(panel2);
		this.setVisible(true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
		
		//try {
        //    Class.forName("oracle.jdbc.OracleDriver");
        //} catch (ClassNotFoundException e) {
        //    e.printStackTrace();
        //}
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
			Admin a1 = new Admin();
			a1.setVisible (true);
			this.setVisible (false);
		}
		else if (ae.getSource() == b1) {
    String s1 = t1.getText();
    String s2 = new String(p1.getPassword());

    // Check if username or password are empty
    if (s1.isEmpty() || s2.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Username and password cannot be empty");
    } else {
        String sql = "SELECT username FROM user_info WHERE username = ? AND password = ?";

        try (Connection conn = Conn.open();
             PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1, s1);  // First parameter (username)
            ps.setString(2, s2);  // Second parameter (password)

            try (ResultSet rs = ps.executeQuery())
            {
                // Does the result set contain any rows (i.e. was the user found)?
                if (rs.next()) {
                    Home ab = new Home(true);
                    ab.setVisible (true);
                    this.setVisible (false);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials");
                }
            }
        }
        // The old version printed this to the console and left the button looking dead.
        // Showing it makes setup problems (missing driver, database down) obvious.
        catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, Conn.explain(e), "Could not sign in", JOptionPane.ERROR_MESSAGE);
        }
    }
}


		}
}
