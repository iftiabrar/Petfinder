package Frame;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import Class.*;

public class Post extends JFrame implements ActionListener, ItemListener
{
	private JPanel panel2;
	private JTextField t1,t2,t4,t5;
	private JTextArea t3;
	private JButton b8,b9;	
	private ImageIcon img,cat, dog, rabbit, birds, vet,fish, pets, img2;
	private JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,lc,photoLabel;
	private Color c1,c2,c3;
	private JComboBox comb3;
	private int imageCounter = 1; // Counter 
private static final int MAX_IMAGES = 3; // Max number of counter
	
	
	public Post()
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
		
		l8=new JLabel();
		l8.setBounds(50,100,100,30);
	    panel2.add(l8);
		
		String s3[] = { "  " ,"Cat." , "Dog.", "Rabbit.", "Goldfish." , "Bird."};
		comb3 = new JComboBox (s3);
		comb3.setBounds (135, 100, 100, 30);
		comb3.setBackground(Color.WHITE);
		comb3.addItemListener(this);
		panel2.add(comb3);
		
		JLabel lx = new JLabel("Category: "); // label for category
		lx.setBounds(50,100, 100, 30);
		panel2.add(lx);
		
		l9=new JLabel("Breed :");
		l9.setBounds(50,150,200,30);
		panel2.add(l9);
		
		t1=new JTextField();
		t1.setBounds(135,150,200,25);
		Border border = BorderFactory.createLineBorder(Color.BLACK); 
		t1.setBorder(border);
		panel2.add(t1);
		
		
		l10=new JLabel("Age :");
		l10.setBounds(50,200,200,30);
		panel2.add(l10);
		
		t2=new JTextField();
		t2.setBounds(135,200,200,30);
		t2.setBorder(border);
		panel2.add(t2);
		
		l11 = new JLabel("Description :");
		l11.setBounds(50,250,200,30);
		panel2.add(l11);
		
		t3 = new JTextArea();
		t3.setBounds(135,250,200,70);
		
		t3.setBorder(border);
		t3.setLineWrap(true);  //line wrapping
		t3.setWrapStyleWord(true);  // Wrap at word boundaries
		panel2.add(t3);
		
        l13=new JLabel("Upload Photo ");
		l13.setBounds(50,330,100,30);
	    panel2.add(l13);
		
		
		b8= new JButton ("Click");
		b8.setBounds (135, 330, 100, 30);
		b8.setBackground (Color.WHITE);
		b8.addActionListener(this);
		panel2.add(b8);
		
		b9= new JButton ("Continue");
		b9.setBounds (300, 400, 100, 30);
		b9.setBackground (Color.WHITE);
		b9.addActionListener(this);
		panel2.add(b9);
		
		lc = new JLabel ("         ");//label for side show
		lc.setBounds(270, 100, 100, 30);
		panel2.add(lc);
		
		
		
		
		photoLabel = new JLabel();
        photoLabel.setPreferredSize(new Dimension(300, 300));
        photoLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		photoLabel.setBounds (450, 100, 300,300);
		panel2.add(photoLabel);
		
		
		
		this.add(new NavBar(this, NavBar.HOME, NavBar.ABOUT));
		this.add(panel2);
		this.setVisible(true);
		this.setSize (800,500);
		this.setLocationRelativeTo(null);
	}
	
	public void itemStateChanged (ItemEvent event)
	{
		if (event.getStateChange() == ItemEvent.SELECTED) 
		{
                    String item = (String) event.getItem();


                    // Add the panel corresponding to the selected item
                    switch (item) 
					{
						case "  ":
						    lc.setText("*No selection*");
							break;
                        case "Cat.":
                            lc.setText("Cat");
					        break;
						case "Dog.":
						    lc.setText("Dog");
							break;
						case "Rabbit.":
						    lc.setText("Rabbit");
							break;
						case "Goldfish.":
						    lc.setText("Goldfish");
							break;
						case "Bird.":
						    lc.setText("Bird");
							break;
                    }
		}
	}
	
	public void actionPerformed (ActionEvent ae)
	{
		if (ae.getSource() == b8)
		{
			addPhoto();
			
			
		}
		else if (ae.getSource() == b9)
		{
			String s1 = (String) comb3.getSelectedItem();
			String s2 = t1.getText();
			String s3 = t2.getText();
			String s4 = t3.getText();

			// trim() matters here: the "no category chosen" entry in the dropdown is
			// two spaces, which is not empty, so the old check let it through and the
			// Post was then silently dropped by PostClass.addPet().
			if (s1 == null || s1.trim().isEmpty() || s2.trim().isEmpty()
				|| s3.trim().isEmpty() || s4.trim().isEmpty())
			{
				JOptionPane.showMessageDialog (this, "Invalid information");
				return;   // stay on the page so the user can correct it
			}

			if (photoLabel.getIcon() == null)
			{
				JOptionPane.showMessageDialog (this, "Please upload a photo before continuing.");
				return;
			}

			// Save the photo first, then record the Post. Previously savePhoto() ran
			// before validation, so an incomplete form still wrote an image file.
			savePhoto(s1);

			PostClass pc = new PostClass (s1,s2,s3,s4);
			pc.addPet();
			JOptionPane.showMessageDialog (this, "Posted successfully");

			Home h1 = new Home();
			h1.setVisible(true);
			this.setVisible(false);
        }
		
	}
	
	 private void addPhoto() 
	 {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            try 
			{
                File selectedFile = fileChooser.getSelectedFile();
                BufferedImage image = ImageIO.read(selectedFile);
                ImageIcon icon = new ImageIcon(image);
                photoLabel.setIcon(icon);
            } 
			catch (Exception ex) 
			{
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error loading image", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
	 }
	 
	 private void savePhoto(String category) 
	{
    // Check if an image is loaded
    if (photoLabel.getIcon() != null) 
	{
        try
		{
            // Get the loaded image from the photoLabel
            ImageIcon icon = (ImageIcon) photoLabel.getIcon();
            BufferedImage image = new BufferedImage(icon.getIconWidth(), icon.getIconHeight(), BufferedImage.TYPE_INT_RGB);
            Graphics g = image.createGraphics();
            icon.paintIcon(null, g, 0, 0);
            g.dispose();
            
            // Define the file path based on the selected category
            String fileName = category.trim() + ".jpg"; // Example: "Cat_1.jpg"
			String directoryPath = "PostImage"; //Directory to save images
            String filePath = directoryPath + File.separator + fileName; // File path with the new file name
            
            // Save the image to the specified file path
               File directory = new File(directoryPath);
        if (!directory.exists()) 
		{
            directory.mkdirs();
        }

        // Save to specified file path
        File outputFile = new File(filePath);
        ImageIO.write(image, "jpg", outputFile); 
            
            //display success message to user
            JOptionPane.showMessageDialog(null, "Image saved successfully in category: " + category, "Success", JOptionPane.INFORMATION_MESSAGE);
            
			imageCounter++;
			
			if (imageCounter > MAX_IMAGES) 
			{
			imageCounter = 1;
			}
			
	   }
	   catch (Exception ex) 
		{
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error saving image", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
	else 
	{
        // Display an error message if no image is loaded
        JOptionPane.showMessageDialog(null, "No image loaded!", "Error", JOptionPane.ERROR_MESSAGE);
    }
	
    }
}
