package Frame;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class About extends JFrame
{
	private JPanel panel2;
	private ImageIcon img, pet, faiza,ifti;
	private JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15;
	private Color c1,c2,c3;
	
	
	public About()
	{
		super ("PetFinder");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		c1 = new Color (200, 191, 231);
		c2 = new Color (173,177,255);
		c3 = new Color (196,114,204);
		
		panel2 = new JPanel ();
		panel2.setLayout (null);
		panel2.setBounds (0, 75, 800, 600);
		panel2.setBackground (Color.WHITE);
		
		
		l1 = new JLabel ("About us");
		l1.setBounds (330, 80, 200, 30);
		l1.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
		panel2.add(l1);
		
		l2 = new JLabel ("<html> The demand for a pet finding app is undeniable in this generation.  Our love towards Domestic animals and seeing them suffer made us more intrigued in the making of Petfinder app. This app lets you choose from a vast selection of pets to choose for adaption. Also if you are in need of saying goodbye to your feral friend, you can always post and give them up to a trusted person who will love and take care of them as much as you did.<html>");
		l2.setBounds (30, 120, 500, 100);
		panel2.add(l2);
		
		pet = new ImageIcon ("Image/ador.jpg");
		JLabel petLabel = new JLabel (pet);
		petLabel.setBounds (520, 90, 250,150);
		panel2.add(petLabel);
		
		l3 = new JLabel ("<html> We, Abrar Faiaz Siddiquy (23-51842-2) and Syeda Faiza Nawar (23-53850-3) OOP1 Section:P, group of 2 people made this project possible with the help of our beloved course instructor Syed Nafiul Shefat sir. This project was made for Object Oriented Programming 1 (OOP1) Java course final project. Most of the refenrence and codes in this program are solely learnt from our OOP1 class and a few extra lines of codes were learnt by us with the help of google and youtube. Thank you for visiting this page, Hope you will like it!<html>");
        l3.setBounds (455, 150, 300, 360);
        panel2.add(l3); 

        ifti = new ImageIcon ("Image/ifti.jpg");
		JLabel iftiLabel = new JLabel (ifti);
		iftiLabel.setBounds (20, 230, 200,200);
		panel2.add(iftiLabel);	

        faiza = new ImageIcon ("Image/faiza.jpg");
		JLabel faizaLabel  = new JLabel (faiza);
		faizaLabel.setBounds (230, 230, 200,200);
		panel2.add(faizaLabel);	
		
		

		this.add(new NavBar(this, NavBar.HOME, NavBar.POST));
		this.add(panel2);
		
		this.setVisible (true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
	}
	

	

}