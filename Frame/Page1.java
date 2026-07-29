package Frame;
import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import Class.*;
import Class.Conn;
import java.sql.*;

public class Page1 extends JFrame implements ActionListener
{
	private JPanel panel, panel2;
	private JTextField t1,t2,t3,t4,t5,t6,t7;
	private JButton b1,b2;
	private JRadioButton r1,r2;	
	private ImageIcon img;
	private JLabel l1,l2,l3,l4,l5,l6,l7, aha,lb2;
	private Color c1,c2,c3;
	private JPasswordField p1,p2;
	 private ButtonGroup grp; 
	
	public Page1()
	{
		super ("PetFinder");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		c1 = new Color (200, 191, 231);
		c2 = new Color (88,19,94);
		c3 = new Color (130,75,135);
		
		panel = new JPanel();
		panel.setLayout(null);
		panel.setBounds (0, 0, 400, 500);
		panel.setBackground (c1);
		
		l1 = new JLabel ("Username: ");
		l1.setBounds (20,60,80, 30);
		l1.setBackground (Color.PINK);
		panel.add(l1);
		
		t1 = new JTextField();
		t1.setBounds (170,60,200,25);
		panel.add(t1);
		
		l2 = new JLabel ("Email: ");
		l2.setBounds (20,100,80, 30);
		l2.setBackground (Color.BLUE);
		panel.add(l2);
		
		t2 = new JTextField();
		t2.setBounds (170,100,200,25);
		panel.add(t2);
		
		l3 = new JLabel ("Password: ");
		l3.setBounds (20,140,80, 30);
		l3.setBackground (Color.BLUE);
		panel.add(l3);
		
		p1 = new JPasswordField ();
		p1.setBounds (170, 140, 200, 25);
		panel.add(p1);
		
		l4 = new JLabel ("Re-Type Password:");
		l4.setBounds (20,180,120, 30);
		l4.setBackground (Color.BLUE);
		panel.add(l4);
		
		p2 = new JPasswordField ();
		p2.setBounds (170, 180, 200, 25);
		panel.add(p2);
		
		l5 = new JLabel ("Phone: ");
		l5.setBounds (20,220,80, 30);
		l5.setBackground (Color.BLUE);
		panel.add(l5);
		
		t5 = new JTextField();
		t5.setBounds (170,220,200,25);
		panel.add(t5);
		
		l6 = new JLabel ("Gender:");
		l6.setBounds (20,260,80, 30);
		l6.setBackground (Color.BLUE);
		panel.add(l6);
		
		r1 = new JRadioButton ("Male");
		r1.setBounds (170, 260, 80,30);
		r1.setBackground(c1);
		panel.add(r1);
		r2 = new JRadioButton ("Female");
		r2.setBounds (250, 260, 80, 30);
		r2.setOpaque(false);
		r2.setBackground(c1);
		panel.add(r2);
		
		grp = new ButtonGroup ();
		grp.add(r1);
		grp.add(r2);
		
		l7 = new JLabel("Address: ");
		l7.setBounds (20,300,80, 30);
		l7.setBackground (Color.BLUE);
		panel.add(l7);
		
		t7 = new JTextField();
		t7.setBounds (170,300,200,25);
		panel.add(t7);
		
		b1 = new JButton ("Sign up");
		b1.setBounds (150, 380, 100, 35);
		b1.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		b1.setBackground (c3);
		b1.addActionListener(this);
		panel.add(b1);
		
		img = new ImageIcon("Image/petfinder.png");
        JLabel imgLabel = new JLabel(img); 
        imgLabel.setBounds(20, 15, 100, 29);
        panel.add(imgLabel);
		
		panel2 = new JPanel();
		panel2.setLayout (null);
		panel2.setBounds (400, 0, 400, 500);
		panel2.setBackground (c3);
		
		aha = new JLabel ("Already have an account?");
		aha.setBackground(c2);
		aha.setBounds (440, 120, 380, 100);
		aha.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
		panel2.add(aha);
		
		lb2 = new JLabel ("Sign in with username and password");
		lb2.setBackground (c2);
		lb2.setBounds (480, 188, 300, 30);
		panel2.add(lb2);
		
		b2 = new JButton ("Sign in");
		b2.setBounds (540, 235, 100, 35);
		b2.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		b2.setBackground (c1);
		b2.addActionListener(this);
		panel2.add(b2);
		
		this.add(panel);
		this.add(panel2);
		this.setVisible(true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
	}
	
	public void actionPerformed (ActionEvent ae)
	{
		if (ae.getSource() == b2)
		{
			Signin s = new Signin();
			s.setVisible (true);
			this.setVisible (false);
		}
		if (ae.getSource() == b1)
		
		{
			String s1 = t1.getText();
			String s2 = new String(p1.getPassword());
			String s3 = new String(p2.getPassword());
			String s4 = t2.getText();
			String s5 = t5.getText();
			String s7 = t7.getText();
			String s8 = null;
              if (r1.isSelected()) {
               s8 = "Male";
               } else if (r2.isSelected()) {
               s8 = "Female";
              }
			
			if (s1.isEmpty() || s2.isEmpty() ||  s3.isEmpty() ||  s4.isEmpty() ||  s5.isEmpty())
			{
				JOptionPane.showMessageDialog (this, "Invalid information");
			}
			else if (!s2.equals(s3))
			{
				JOptionPane.showMessageDialog (this, "Retype password wrong!");
				p1.setText("");
                p2.setText("");
			}				
			
			else if (s8 == null) 
			{
               JOptionPane.showMessageDialog(this, "Please select a gender.");
            }
			else
			{
				String checkSql = "SELECT COUNT(*) FROM user_info WHERE username = ?";

				// Columns are named explicitly. The old statement was
				// "INSERT INTO user_info VALUES(?,?,?,?,?,?)", which relied on the
				// physical column order of the table and silently wrote the values
				// into the wrong columns if that order ever differed.
				String sql = "INSERT INTO user_info (username, password, email, phone, gender, address) "
				           + "VALUES (?, ?, ?, ?, ?, ?)";

				try (Connection conn = Conn.open())
				{
					conn.setAutoCommit(true);

					boolean taken = false;
					try (PreparedStatement checkStmt = conn.prepareStatement(checkSql))
					{
						checkStmt.setString(1, s1);
						try (ResultSet rs = checkStmt.executeQuery())
						{
							taken = rs.next() && rs.getInt(1) > 0;
						}
					}

					if (taken)
					{
						JOptionPane.showMessageDialog(this, "Username is already taken. Please choose a different one.");
					}
					else
					{
						int rowsInserted;
						try (PreparedStatement ps = conn.prepareStatement(sql))
						{
							ps.setString(1, s1);  // username
							ps.setString(2, s2);  // password
							ps.setString(3, s4);  // email
							ps.setString(4, s5);  // phone
							ps.setString(5, s8);  // gender
							ps.setString(6, s7);  // address

							rowsInserted = ps.executeUpdate();
						}

						if (rowsInserted > 0)
						{
							JOptionPane.showMessageDialog(this, "Welcome to petfinder " + s1 + "!");
							Signin si = new Signin();
							si.setVisible (true);
							this.setVisible (false);
						}
						else
						{
							JOptionPane.showMessageDialog(this, "Failed to register user");
						}
					}
				}
				catch (Exception e) {
					e.printStackTrace();
					JOptionPane.showMessageDialog(this, Conn.explain(e), "Could not sign up", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}
}
		