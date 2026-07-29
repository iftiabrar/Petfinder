package Frame;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import java.io.*;
import Class.*;

public class Fishpost extends JFrame implements ActionListener
{
	private JPanel panel2;
	private JButton b2;
	private ImageIcon img, ifti, faiza, doc1, doc2;
	private JLabel l1,l2,l3,l45,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16;
	private Color c1,c2,c3;
	
	
	public Fishpost()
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
		
		String[] labels = { "-", "-", "-", "-" };
		
		String file = "./Goldfish.txt";
		
		 try 
        {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) 
            {
                String[] fields = line.split("\t"); // Split the line using tab as the delimiter
                if (fields.length == 4) 
                {
                  // Add the fields to the table
                    labels[0] = fields[0]; // Category
                    labels[1] = fields[1]; // Breed
                    labels[2] = fields[2]; // Age
                    labels[3] = fields[3]; // Description
                }
            }
             reader.close();
        }
        catch (IOException ex) 
        {
            ex.printStackTrace(); // Print the stack trace if an error occurs
        }
		
		
		// getResource() returns null when nothing has been posted in this category yet.
		// Passing that null straight to ImageIcon used to throw a NullPointerException
		// and the page never opened.
		java.net.URL photoUrl = getClass().getClassLoader().getResource("PostImage/Goldfish..jpg");
		ifti = (photoUrl == null) ? null : new ImageIcon(photoUrl);

		JLabel iftiLabel;
		if (ifti == null || ifti.getImageLoadStatus() == MediaTracker.ERRORED)
		{
			System.out.println("No photo found for PostImage/Goldfish..jpg");
			iftiLabel = new JLabel ("No photo posted yet", SwingConstants.CENTER);
			iftiLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		}
		else
		{
			iftiLabel = new JLabel (ifti);
		}
		iftiLabel.setBounds (20, 90, 300,300);
		panel2.add(iftiLabel);
		
		l1 = new JLabel ("Category: "+ labels[0]);
		l1.setBounds (350, 120, 150, 30);
		l1.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		panel2.add(l1);
		
		l2 = new JLabel ("Breed: "+ labels[1]);
		l2.setBounds (350, 160, 150, 30);
		l2.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		panel2.add(l2);
		
		l3 = new JLabel ("Age: "+ labels[2]);
		l3.setBounds (350, 200, 150, 30);
		l3.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		panel2.add(l3);
		
		l4 = new JLabel ("<html>Description: "+ labels[3]+ "</html>");
		l4.setBounds (350, 240, 250, 100);
		l4.setFont (new Font ("Comic Sans MS" , Font.BOLD, 16));
		panel2.add(l4);
		
		l5  = new JLabel ("<html> Contact: 01700000001 or 01700000002 to connect to the owner of the pet</html>");
		l5.setBounds(550, 100, 250, 100);
		l5.setFont (new Font ("Aldhabi" , Font.BOLD, 16));
		panel2.add(l5);
		
		b2 = new JButton ("Continue");
		b2.setBounds (380, 400, 100, 30);
		b2.setBackground (Color.WHITE);
		b2.addActionListener(this);
		panel2.add(b2);
		
		this.add(new NavBar(this, NavBar.HOME, NavBar.ABOUT));
		this.add(panel2);
		this.setVisible (true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
	}


public void actionPerformed (ActionEvent ae)
	{
		if (ae.getSource() == b2)
		{
			Home h = new Home(false);
			h.setVisible (true);
			this.setVisible (false);
			
		}
	}
	

}