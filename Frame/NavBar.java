package Frame;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * The purple bar across the top of every PetFinder screen.
 *
 * This used to be copy-pasted into twelve separate frames - the logo, two
 * navigation buttons, two dropdowns, and a switch statement handling every
 * destination, repeated verbatim each time. Adding a menu entry meant editing
 * twelve files and getting it right twelve times.
 *
 * Now each screen just does:
 *
 *     this.add(new NavBar(this, NavBar.HOME, NavBar.ABOUT));
 *
 * and the bar takes care of building itself and navigating away.
 */
public class NavBar extends JPanel implements ActionListener, ItemListener
{
	/** Labels a screen can put in the two button slots. A screen never links to itself. */
	public static final String HOME  = "Home";
	public static final String POST  = "Post";
	public static final String ABOUT = "About us";

	private static final Color BAR_COLOUR = new Color(196, 114, 204);

	private static final String[] CATEGORIES =
		{ "Categories", "Cat", "Dog", "Rabbit", "Goldfish", "Bird" };

	private static final String[] OTHERS =
		{ "Others", "Pet Food", "Pet toy", "Vet", "Grooming", "Log out" };

	private final JFrame owner;
	private final JButton leftButton;
	private final JButton rightButton;

	/**
	 * @param owner       the window this bar sits in; it is hidden when the user navigates away
	 * @param leftLabel   button at x=290, one of HOME or POST
	 * @param rightLabel  button at x=410, one of ABOUT or POST
	 */
	public NavBar(JFrame owner, String leftLabel, String rightLabel)
	{
		this.owner = owner;

		setLayout(null);
		setBounds(0, 0, 800, 75);
		setBackground(BAR_COLOUR);
		setBorder(BorderFactory.createRaisedBevelBorder());

		JLabel logo = new JLabel(new ImageIcon("Image/golla.png"));
		logo.setBounds(20, 10, 60, 60);
		add(logo);

		leftButton  = addButton(leftLabel, 290);
		rightButton = addButton(rightLabel, 410);

		addDropdown(CATEGORIES, 530);
		addDropdown(OTHERS, 650);
	}

	private JButton addButton(String label, int x)
	{
		JButton button = new JButton(label);
		button.setBounds(x, 20, 100, 30);
		button.setBackground(Color.WHITE);
		button.addActionListener(this);
		add(button);
		return button;
	}

	private void addDropdown(String[] items, int x)
	{
		JComboBox<String> box = new JComboBox<String>(items);
		box.setBounds(x, 20, 100, 30);
		box.setBackground(Color.WHITE);
		box.addItemListener(this);
		add(box);
	}

	public void actionPerformed(ActionEvent ae)
	{
		Object source = ae.getSource();
		if (source == leftButton)
		{
			openByLabel(leftButton.getText());
		}
		else if (source == rightButton)
		{
			openByLabel(rightButton.getText());
		}
	}

	public void itemStateChanged(ItemEvent event)
	{
		if (event.getStateChange() != ItemEvent.SELECTED)
		{
			return;
		}
		openByLabel((String) event.getItem());
	}

	/** Single place that maps a menu label to the screen it opens. */
	private void openByLabel(String label)
	{
		if (label == null)
		{
			return;
		}

		if (label.equals(HOME))              go(new Home(false));
		else if (label.equals(POST))         go(new Post());
		else if (label.equals(ABOUT))        go(new About());
		else if (label.equals("Cat"))        go(new Catpost());
		else if (label.equals("Dog"))        go(new Dogpost());
		else if (label.equals("Rabbit"))     go(new Rabbitpost());
		else if (label.equals("Goldfish"))   go(new Fishpost());
		else if (label.equals("Bird"))       go(new Birdpost());
		else if (label.equals("Pet Food"))   go(new Food());
		else if (label.equals("Pet toy"))    go(new Toys());
		else if (label.equals("Grooming"))   go(new Grooming());
		else if (label.equals("Vet"))        go(new Vet());
		else if (label.equals("Log out"))
		{
			JOptionPane.showMessageDialog(owner, "Logging out");
			go(new Signin());
		}
		// "Categories" and "Others" are the placeholder captions - nothing to do.
	}

	private void go(JFrame next)
	{
		next.setVisible(true);
		owner.setVisible(false);
	}
}
