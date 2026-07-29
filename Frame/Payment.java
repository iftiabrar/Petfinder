package Frame;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Payment extends JFrame implements MouseListener,ActionListener
{
	private JPanel panel2;
	private JTextField t1,t2,t4,t5,t11,t12,t13,t14;
	private JTextArea t3;
	private ImageIcon img,image,visa,amc,master;
	private JButton b1,b2,b3,b4,b5,b6,b7,b8,b9;	
	private JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13;
	private Color c1,c2,c3;
	private JComboBox comb1;
	private int count;
	
	public Payment()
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
		
		visa = new ImageIcon("Image/visa.png");
        JLabel visaLabel = new JLabel(visa); 
        visaLabel.setBounds(50,180, 40, 40);
        panel2.add(visaLabel);
		
		image = new ImageIcon("Image/images.png");
        JLabel imageLabel = new JLabel(image); 
        imageLabel.setBounds(90,180, 40, 40);
        panel2.add(imageLabel);
		
		master = new ImageIcon("Image/master.png");
        JLabel masterLabel = new JLabel(master); 
        masterLabel.setBounds(130,180, 40, 40);
        panel2.add(masterLabel);
		
		amc = new ImageIcon("Image/amc.png");
        JLabel amcLabel = new JLabel(amc); 
        amcLabel.setBounds(170,180, 40, 40);
        panel2.add(amcLabel);
		
		l1 = new JLabel("ostbd");
		l1.setBounds(400,100,100,30);
		panel2.add(l1);
		
		
		
		JRadioButton r1 = new JRadioButton ("Other cards");
		r1.setBounds (210, 190, 100,30);
		r1.setBackground(Color.WHITE);
		panel2.add(r1);
		
		
		b1 = new JButton("Card Payment");
		b1.setBounds(0,130,380,30);
		b1.setBackground(c3);
	    panel2.add(b1);
		
		b2 = new JButton("Mobile Payment");
		b2.setBounds(380,130, 500,30);
		b2.setBackground(c3);
		b2.addActionListener(this);
		panel2.add(b2);
		
		b3 = new JButton("Home");
		b3.setBounds(260,420,100,30);
		b3.setBackground(Color.WHITE);
		b3.addActionListener(this);
		panel2.add(b3);
		
		b4 = new JButton("Continue");
		b4.setBounds(380,420,100,30);
		b4.setBackground(Color.WHITE);
		b4.addActionListener(this);
	    panel2.add(b4);
		
		
	    
		
        
		t11 = new JTextField("Enter Card Number");
        t11.setBounds(50, 240, 200, 30);
		t11.addMouseListener(this);
        panel2.add(t11);
		
		t12 = new JTextField("MM/YY");
        t12.setBounds(50, 300, 200, 30);
		t12.addMouseListener(this);
        panel2.add(t12);
		
		t13 = new JTextField("CVC/CVV");
        t13.setBounds(330, 300, 200, 30);
		t13.addMouseListener(this);
        panel2.add(t13);
		
		t14 = new JTextField("Enter Holder Name");
        t14.setBounds(50, 360, 200, 30);
		t14.addMouseListener(this);
        panel2.add(t14);
	
	    this.add(panel2);
		this.setVisible(true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
		
		l2 = new JLabel ("Total: "+ count +" Tk only");
		l2.setBounds (500, 420, 150, 30);
		panel2.add(l2);
		
		//this.count = count;
	}

        public void mouseClicked(MouseEvent e)
		{
		    JTextField source = (JTextField) e.getSource();
            if (source.getText().equals("Enter Card Number") || source.getText().equals("MM/YY")||source.getText().equals("CVC/CVV")|| source.getText().equals("Enter Holder Name") ) 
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
			String s2 = t12.getText();
			String s3 = t13.getText();
			String s4 = t14.getText();
			if(s1.isEmpty()||s2.isEmpty()||s3.isEmpty()||s4.isEmpty() || t11.getText().equals("Enter Card Number") || t12.getText().equals("MM/YY") || t13.getText().equals("CVC/CVV") || t14.getText().equals("Enter Holder Name") )
			{
				JOptionPane.showMessageDialog(this, "Invalid Information");
			}
			else
			{
				JOptionPane.showMessageDialog (this,"Payment Successful");
				Home h = new Home(false);
				h.setVisible (true);
				this.setVisible(false);
			}
		}
		if (ae.getSource() == b2)
		{
			Mobile m = new Mobile();
			m.setVisible (true);
			this.setVisible(false);
		}
		if (ae.getSource() == b3)
		{
			Home h = new Home();
			h.setVisible(true);
			this.setVisible(false);
		}
			
	}
		
		
    
}
		
		