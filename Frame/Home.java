package Frame;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class Home extends JFrame implements ActionListener, MouseListener
{
	private JPanel panel2;
	private JTextField t1,t2;;
	private JButton b2,b3,b4,b5,b6,b7;	
	private ImageIcon img,cat, dog, rabbit, birds, vet,fish, pets, img2;
	private JLabel l1,l2,l3,l4,l5,l6,l7;
	private Color c1,c2,c3;
	
	public Home(boolean showLoadingScreen) 
{
    super("PetFinder");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    if (showLoadingScreen) {
        JDialog loadingScreen = new JDialog();
        loadingScreen.setTitle("Loading...");
        loadingScreen.setSize(800, 420);
        loadingScreen.setLocationRelativeTo(null);
        loadingScreen.setUndecorated(true);
        loadingScreen.setLayout(new BorderLayout());

        // File on disk is Loading.gif - the old "Loading.GIF" only worked on Windows,
        // where filenames are case-insensitive. It silently failed on Linux and macOS.
        ImageIcon loadingGif = new ImageIcon("Image/Loading.gif");
        JLabel gifLabel = new JLabel(loadingGif, SwingConstants.CENTER);
        loadingScreen.add(gifLabel, BorderLayout.CENTER);

        loadingScreen.setVisible(true);

        Timer timer = new Timer(2500, e -> {
            loadingScreen.dispose();
            initializeUI();
        });
        timer.setRepeats(false);
        timer.start();
    } else {
        initializeUI();
    }
}

      public Home() 
	  {
        this(false); // Calls the main constructor with default argument
      }

    private void initializeUI()
	{
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		c1 = new Color (132, 77, 138);
		c2 = new Color (173,177,255);
		c3 = new Color (196,114,204);
		
		panel2 = new JPanel ();
		panel2.setLayout (null);
		panel2.setBounds (0, 75, 800, 425);
		panel2.setBackground (Color.WHITE);
		
		
		cat = new ImageIcon ("Image/billu.png");
		b2 = new JButton ( cat);
		b2.setBounds (40, 315, 95, 115);
		b2.setBackground (c1);
		b2.addMouseListener(this);
		b2.addActionListener(this);
		panel2.add(b2);
		
		dog = new ImageIcon ("Image/doggo.png");
		b3 = new JButton (dog);
		b3.setBounds (160, 315, 95, 115);
		b3.setBackground (c1);
		b3.addMouseListener(this);
		b3.addActionListener(this);
		panel2.add(b3);
		
		rabbit = new ImageIcon ("Image/rabbit.png");
		b4 = new JButton (rabbit);
		b4.setBounds (280, 315, 95, 115);
		b4.setBackground (c1);
		b4.addMouseListener(this);
		b4.addActionListener(this);
		panel2.add(b4);
		
		birds = new ImageIcon ("Image/pokkhi.png");
		b5 = new JButton (birds);
		b5.setBounds (400, 315, 95, 115);
		b5.setBackground (c1);
		b5.addMouseListener(this);
		b5.addActionListener(this);
		panel2.add(b5);
		
		fish = new ImageIcon ("Image/machli.png");
		b6 = new JButton (fish);
		b6.setBounds (520, 315, 95, 115);
		b6.setBackground (c1);
		b6.addMouseListener(this);
		b6.addActionListener(this);
		panel2.add(b6);
		
		vet = new ImageIcon ("Image/vet.png");
		b7 = new JButton (vet);
		b7.setBounds (640, 315, 95, 115);
		b7.setBackground (c1);
		b7.addActionListener(this);
		b7.addMouseListener(this);
		panel2.add(b7);
		
		pets = new ImageIcon ("Image/pet.jpg");
		JLabel pet = new JLabel (pets);
		pet.setBounds( 0, 70, 800, 229);
		panel2.add(pet);
		
		
		this.add(new NavBar(this, NavBar.POST, NavBar.ABOUT));
		this.add(panel2);
		this.setVisible(true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
	}
	
	
	
	public void actionPerformed (ActionEvent ae)
	{
		if (ae.getSource() == b7)
		{
			Vet v = new Vet();
			v.setVisible (true);
			this.setVisible(false);
	    }
		else if (ae.getSource() == b2)
		{
			Catpost c1= new Catpost();
			c1.setVisible (true);
			this.setVisible (false);
		}
		else if (ae.getSource() == b3)
		{
			Dogpost d1= new Dogpost();
			d1.setVisible (true);
			this.setVisible (false);
		}
		else if (ae.getSource() == b4)
		{
			Rabbitpost r1= new Rabbitpost();
			r1.setVisible (true);
			this.setVisible (false);
		}
		else if (ae.getSource() == b5)
		{
			Birdpost b1= new Birdpost();
			b1.setVisible (true);
			this.setVisible (false);
		}
		else if (ae.getSource() == b6)
		{
			Fishpost f1= new Fishpost();
			f1.setVisible (true);
			this.setVisible (false);
		}
	}
	

	
	public void mouseClicked (MouseEvent me) {}
	public void mousePressed (MouseEvent me) {}
	public void mouseReleased (MouseEvent me) {}
	public void mouseEntered (MouseEvent me) 
	{
		if (me.getSource() == b2)
		{
			b2.setBackground (c3);
		}
		else if (me.getSource() == b3)
		{
			b3.setBackground (c3);
		}
		else if (me.getSource() == b4)
		{
			b4.setBackground (c3);
		}
		else if (me.getSource() == b5)
		{
			b5.setBackground (c3);
		}
		else if (me.getSource() == b6)
		{
			b6.setBackground (c3);
		}
		else if (me.getSource() == b7)
		{
			b7.setBackground (c3);
		}
	}
	public void mouseExited (MouseEvent me) 
	{
			if (me.getSource() == b2)
		{
			b2.setBackground (c1);
		}
		else if (me.getSource() == b3)
		{
			b3.setBackground (c1);
		}
		else if (me.getSource() == b4)
		{
			b4.setBackground (c1);
		}
		else if (me.getSource() == b5)
		{
			b5.setBackground (c1);
		}
		else if (me.getSource() == b6)
		{
			b6.setBackground (c1);
		}
		else if (me.getSource() == b7)
		{
			b7.setBackground (c1);
		}
	}
}