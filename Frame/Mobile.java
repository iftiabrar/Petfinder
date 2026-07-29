package Frame;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Mobile extends JFrame implements ActionListener
{
	private JPanel panel2;
	private JTextField t1,t2,t4,t5;
	private JTextArea t3;
	private ImageIcon img,nagad,bkash,upay,rocket;
	private JButton b1,b2,b3,b4,b5,b6,b7,b8,b9;	
	private JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13;
	private Color c1,c2,c3;
	private JComboBox comb1;
	private int count;
	
	public Mobile()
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
		panel2.add(b2);
		
        bkash = new ImageIcon("Image/bkash.png");
        b3 = new JButton(bkash); 
        b3.setBounds(100,200, 160, 110);
		b3.addActionListener(this);
        panel2.add(b3);
		
		nagad = new ImageIcon("Image/nagad.png");
        b4 = new JButton(nagad); 
        b4.setBounds(400,210, 150, 78);
		b4.addActionListener(this);
        panel2.add(b4);
		
		rocket = new ImageIcon("Image/rocket.png");
        b5 = new JButton(rocket); 
        b5.setBounds(100,330, 150, 75);
		b5.addActionListener(this);
        panel2.add(b5);
		
		upay = new ImageIcon("Image/upay.png");
        b6 = new JButton(upay); 
        b6.setBounds(400,330, 150, 75);
		b6.addActionListener(this);
        panel2.add(b6);
		
				
		
		
		this.add(panel2);
		this.setVisible(true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
		//this.count = count;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		if (ae.getSource()==b3 || ae.getSource() == b4 || ae.getSource() == b5 || ae.getSource() == b6)
		{
			PaymentProcess p1 = new PaymentProcess();
			p1.setVisible(true);
			this.setVisible(false);
		}
		
		if (ae.getSource() == b1)
		{
			Payment m = new Payment();
			m.setVisible(true);
			this.setVisible(false);
		}
		
			
	}
}