package Frame;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class Vet extends JFrame
{
	private JPanel panel2;
	private ImageIcon img, ifti, faiza, doc1, doc2;
	private JLabel l1,l2,l3,l45,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16;
	private Color c1,c2,c3;
	
	
	public Vet()
	{
		super ("PetFinder");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		c1 = new Color (200, 191, 231);
		c2 = new Color (173,177,255);
		c3 = new Color (196,114,204);
		
		panel2 = new JPanel ();
		panel2.setLayout (null);
		panel2.setBounds (0, 75, 800, 425);
		panel2.setBackground (Color.WHITE);
		
		
		ifti = new ImageIcon ("Image/difti.png");
		JLabel iftiLabel = new JLabel (ifti);
		iftiLabel.setBounds (20, 90, 150,150);
		panel2.add(iftiLabel);
		
		l1 = new JLabel ("Name:  Ifti Abrar");
		l1.setBounds (190, 110, 100, 20);
		panel2.add(l1);
		
		l2 = new JLabel ("BVSc, [BCVS]Dh, MMedVet (EM)");
		l2.setBounds (190, 135, 200,20);
		panel2.add (l2);
		
		l3= new JLabel ("Contact: 01700000001");
		l3.setBounds (190, 160, 200, 20);
		panel2.add(l3);
		
		l4 = new JLabel ("Sun-Wed (4:00-9:00)pm");
		l4.setBounds (190,185, 200,20);
		panel2.add(l4);
		
		faiza = new ImageIcon ("Image/dfaiza.png");
		JLabel faizaLabel  = new JLabel (faiza);
		faizaLabel.setBounds (400, 90, 150,150);
		panel2.add(faizaLabel);
		
		l5 = new JLabel ("Name: Faiza Nawar");
		l5.setBounds (570, 110, 200, 20);
		panel2.add(l5);
		
		l6 = new JLabel ("BVSc, [NDRI]Karnal, MMedVet (ES)");
		l6.setBounds (570, 135, 200, 20);
		panel2.add(l6);
		
		l7 = new JLabel ("Contact: 01700000002");
		l7.setBounds (570, 160, 200, 20);
		panel2.add(l7);
		
		l8 = new JLabel ("Sat-Thu (2:00-6:00)pm");
		l8.setBounds (570,185, 200,20);
		panel2.add(l8);
		
		doc1 = new ImageIcon ("Image/doc1.png");
		JLabel doc11  = new JLabel (doc1);
		doc11.setBounds (400, 300, 150,150);
		panel2.add(doc11);
		
		l9 = new JLabel ("Name: Karan Bhoumik");
		l9.setBounds (570, 320, 200, 20);
		panel2.add(l9);
		
		l10 = new JLabel ("BVSc, [NCSU]Ohio, MMedVet (EM)");
		l10.setBounds (570, 345, 200, 20);
		panel2.add(l10);
		
		l11 = new JLabel ("Contact: 01700000003");
		l11.setBounds (570, 370, 200, 20);
		panel2.add(l11);
		
		l12 = new JLabel ("Thu-Sun (7:00-10:00)pm");
		l12.setBounds (570,395, 200,20);
		panel2.add(l12);
		
		doc2 = new ImageIcon ("Image/doc2.png");
		JLabel doc12  = new JLabel (doc2);
		doc12.setBounds (20, 300, 150,150);
		panel2.add(doc12);
		
		l13 = new JLabel ("Name: Sarah alexis");
		l13.setBounds (190, 320, 200, 20);
		panel2.add(l13);
		
		l14 = new JLabel ("BVSc, [IVRI]SC, MMedVet (ES)");
		l14.setBounds (190, 345, 200, 20);
		panel2.add(l14);
		
		l15 = new JLabel ("Mon-Wed (8:00-12:00)am");
		l15.setBounds (190, 395, 200, 20);
		panel2.add(l15);
		
		l16 = new JLabel("Contact: 01700000004");
		l16.setBounds (190, 370, 200,20);
		panel2.add (l16);
		
		this.add(new NavBar(this, NavBar.HOME, NavBar.ABOUT));
		this.add(panel2);
		this.setVisible (true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
	}
	

	

}