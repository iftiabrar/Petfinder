package Frame;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class PaymentProcess extends JFrame implements MouseListener, ActionListener
{
	private JPanel panel2;
	private JTextField t1,t2,t4,t5,t11,t12,t13;
	private JTextArea t3;
	private ImageIcon img,nagad,bkash,upay,rocket;
	private JButton b1,b2,b3,b4,b5,b6,b7,b8,b9;	
	private JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13;
	private Color c1,c2,c3;
	private JComboBox comb1;
	private JPasswordField p1;
	private int count;
	
	public PaymentProcess()
	{
		super ("");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		c1 = new Color (200, 191, 231);
		c2 = new Color (173,177,255);
		c3 = new Color (196,114,204);
		
		panel2 = new JPanel ();
		panel2.setLayout (null);
		panel2.setBounds (0, 0, 800, 425);
		panel2.setBackground (Color.WHITE);
		
		img = new ImageIcon("Image/golla.png");
        JLabel imgLabel = new JLabel(img); 
        imgLabel.setBounds(370,10, 90, 90);
        panel2.add(imgLabel);
		
		
		l1 = new JLabel("ostbd");
		l1.setBounds(400,90,100,30);
		panel2.add(l1);
		
		
		b1 = new JButton("Card Payment");
		b1.setBounds(0,130,380,30);
		b1.setBackground(c3);
		b1.addActionListener(this);
	    panel2.add(b1);
		
		b2 = new JButton("Mobile Payment");
		b2.setBounds(380,130, 500,30);
		b2.setBackground(c3);
		b2.addActionListener(this);
		panel2.add(b2);
		
		
		t11 = new JTextField("Enter Your Mobile Number"); // numberField
        t11.setBounds(90, 210, 200, 30);
		t11.addMouseListener(this);
        panel2.add(t11);
		
		p1 = new JPasswordField("Enter Your Pin");
        p1.setBounds(90, 270, 200, 30);
		p1.addMouseListener(this);
        panel2.add(p1);
		
		t12 = new JTextField("Enter Your Name");
        t12.setBounds(90, 330, 200, 30);
		t12.addMouseListener(this);
        panel2.add(t12);
		
		b4 = new JButton("Tap To Confirm");
		b4.setBounds(380,420,150,30);
		b4.setBackground(Color.WHITE);
		b4.addActionListener(this);
	    panel2.add(b4);
		
		b3 = new JButton("Home");
		b3.setBounds(260,420,100,30);
		b3.setBackground(Color.WHITE);
		b3.addActionListener(this);
		panel2.add(b3);
		
		l2 = new JLabel ("Total: "+ count+" Tk only");
		l2.setBounds (550, 420, 150, 30);
		panel2.add(l2);
		
	
	    this.add(panel2);
		this.setVisible(true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
		this.count = count;
	}

        public void mouseClicked(MouseEvent e)
		{
		    JTextField source = (JTextField) e.getSource();
            if (source.getText().equals("Enter Your Mobile Number") ||source.getText().equals("Enter Your Pin")|| source.getText().equals("Enter Your Name") ) 
		    {
                source.setText("");
            }
		}
				 
			
        

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
	
	
	
	public void actionPerformed(ActionEvent ae)
	{
		if (ae.getSource()==b4)
		{
			String s1 = t11.getText();
			String s2 = new String(p1.getPassword());
			String s3 = t12.getText();
			if(s1.isEmpty()||s2.isEmpty()||s3.isEmpty() || t11.getText().equals("Enter Your Mobile Number") || new String(p1.getPassword()).equals("Enter Your Pin") || t12.getText().equals("Enter Your Name") )
			{
				JOptionPane.showMessageDialog(this, "Invalid Information");
			}
			else
			{
				JOptionPane.showMessageDialog (this,"Payment Successful");
				Home h = new Home();
				h.setVisible (true);
				this.setVisible(false);
			}
		}
		
		if (ae.getSource() == b2)
		{
			Mobile m = new Mobile();
			m.setVisible(true);
			this.setVisible(false);
		}
		else if (ae.getSource() == b1)
		{
			Payment pr = new Payment();
			pr.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource() == b3)
		{
			Home h = new Home(false);
			h.setVisible(true);
			this.setVisible(false);
		}
		
			
	}
}
