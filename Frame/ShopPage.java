package Frame;

import Class.Conn;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Shared shop screen for Food, Toys and Grooming.
 *
 * These three pages used to be three separate 1,000-line classes that were about
 * 93% identical - the same six-product grid and the same twelve copy-pasted
 * blocks of JDBC, differing only in the item number baked into each SQL string.
 * A subclass now supplies six Products and everything else happens here.
 *
 * Quantities live in the product_sales table, which schema.sql seeds with
 * item numbers 1-18. This class only ever updates those rows; it never inserts.
 */
public abstract class ShopPage extends JFrame implements ActionListener
{
	/** One purchasable item, matching a row in product_sales. */
	protected static class Product
	{
		final int itemNo;
		final String name;
		final int price;
		final String imagePath;

		protected Product(int itemNo, String name, int price, String imagePath)
		{
			this.itemNo = itemNo;
			this.name = name;
			this.price = price;
			this.imagePath = imagePath;
		}
	}

	// Two columns, three rows - the layout the original pages used.
	private static final int[] COLUMN_IMAGE_X = { 30, 435 };
	private static final int[] COLUMN_TEXT_X  = { 160, 550 };
	private static final int[] COLUMN_QTY_X   = { 280, 660 };
	private static final int[] ROW_Y          = { 100, 230, 340 };

	private final Map<JButton, Product> addButtons = new HashMap<JButton, Product>();
	private final Map<JButton, Product> removeButtons = new HashMap<JButton, Product>();
	private final Map<Integer, JLabel> quantityLabels = new HashMap<Integer, JLabel>();

	private final Product[] products;
	private JLabel totalLabel;
	private JButton buyNow;

	protected ShopPage(Product[] products)
	{
		super("PetFinder");
		this.products = products;
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel body = new JPanel();
		body.setLayout(null);
		body.setBounds(0, 75, 800, 425);
		body.setBackground(Color.WHITE);

		for (int i = 0; i < products.length; i++)
		{
			addProductSlot(body, products[i], i);
		}

		totalLabel = new JLabel("");
		totalLabel.setBounds(470, 425, 100, 20);
		body.add(totalLabel);

		buyNow = new JButton("Buy Now");
		buyNow.setBounds(360, 425, 100, 30);
		buyNow.setBackground(Color.WHITE);
		buyNow.addActionListener(this);
		body.add(buyNow);

		// Order matters. The frame keeps its default BorderLayout, so the last
		// component added takes the CENTER slot and is stretched to fill the
		// window, while earlier ones keep the bounds they were given and paint on
		// top. Every original PetFinder screen relied on this, so the nav bar has
		// to go in first.
		this.add(new NavBar(this, NavBar.HOME, NavBar.ABOUT));
		this.add(body);

		this.setSize(800, 500);
		this.setLocationRelativeTo(null);
		this.setVisible(true);

		refreshFromDatabase();
	}

	/** Builds one product cell: picture, name, quantity, price and the two buttons. */
	private void addProductSlot(JPanel body, Product product, int index)
	{
		int column = index % 2;
		int row = index / 2;

		int imageX = COLUMN_IMAGE_X[column];
		int textX = COLUMN_TEXT_X[column];
		int qtyX = COLUMN_QTY_X[column];
		int y = ROW_Y[row];

		JLabel picture = new JLabel(new ImageIcon(product.imagePath));
		picture.setBounds(imageX, y, 80, 80);
		body.add(picture);

		JLabel name = new JLabel(product.name);
		name.setBounds(textX, y + 15, 120, 20);
		body.add(name);

		JLabel quantity = new JLabel("Selected 0");
		quantity.setBounds(qtyX, y + 15, 100, 20);
		body.add(quantity);
		quantityLabels.put(Integer.valueOf(product.itemNo), quantity);

		JLabel price = new JLabel("Price : " + product.price + " BDT");
		price.setBounds(textX, y + 35, 200, 20);
		body.add(price);

		JButton add = new JButton("Add");
		add.setBounds(textX, y + 55, 80, 20);
		add.setBackground(Color.WHITE);
		add.addActionListener(this);
		body.add(add);
		addButtons.put(add, product);

		JButton remove = new JButton("Remove");
		remove.setBounds(textX + 100, y + 55, 100, 20);
		remove.setBackground(Color.WHITE);
		remove.addActionListener(this);
		body.add(remove);
		removeButtons.put(remove, product);
	}

	public void actionPerformed(ActionEvent ae)
	{
		Object source = ae.getSource();

		if (source == buyNow)
		{
			Payment payment = new Payment();
			payment.setVisible(true);
			this.setVisible(false);
			return;
		}

		Product product = addButtons.get(source);
		if (product != null)
		{
			changeQuantity(product, +1);
			return;
		}

		product = removeButtons.get(source);
		if (product != null)
		{
			changeQuantity(product, -1);
		}
	}

	/**
	 * Adds or removes one unit of a product. This single method replaced twelve
	 * near-identical blocks per page.
	 */
	private void changeQuantity(Product product, int delta)
	{
		String sql = delta > 0
			? "UPDATE product_sales SET quantity = quantity + 1, "
			  + "total = (quantity + 1) * unit_price WHERE item_no = ?"
			: "UPDATE product_sales SET quantity = quantity - 1, "
			  + "total = (quantity - 1) * unit_price WHERE item_no = ?";

		try (Connection conn = Conn.open())
		{
			conn.setAutoCommit(true);

			// Never let a basket go negative.
			if (delta < 0 && readQuantity(conn, product.itemNo) <= 0)
			{
				JOptionPane.showMessageDialog(this,
					"There is nothing to remove for " + product.name + ".");
				return;
			}

			int rowsUpdated;
			try (PreparedStatement ps = conn.prepareStatement(sql))
			{
				ps.setInt(1, product.itemNo);
				rowsUpdated = ps.executeUpdate();
			}

			if (rowsUpdated == 0)
			{
				JOptionPane.showMessageDialog(this,
					"No product_sales row for item " + product.itemNo + ".\n"
					+ "Run schema.sql to create the 18 shop rows.");
				return;
			}

			showQuantity(product.itemNo, readQuantity(conn, product.itemNo));
			showTotal(readTotal(conn));
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, Conn.explain(e),
				"Could not update the basket", JOptionPane.ERROR_MESSAGE);
		}
	}

	/** Pulls every quantity and the running total in one connection, on page load. */
	private void refreshFromDatabase()
	{
		try (Connection conn = Conn.open())
		{
			for (int i = 0; i < products.length; i++)
			{
				showQuantity(products[i].itemNo, readQuantity(conn, products[i].itemNo));
			}
			showTotal(readTotal(conn));
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, Conn.explain(e),
				"Could not load the basket", JOptionPane.ERROR_MESSAGE);
		}
	}

	private int readQuantity(Connection conn, int itemNo) throws SQLException
	{
		try (PreparedStatement ps =
				conn.prepareStatement("SELECT quantity FROM product_sales WHERE item_no = ?"))
		{
			ps.setInt(1, itemNo);
			try (ResultSet rs = ps.executeQuery())
			{
				return rs.next() ? rs.getInt(1) : 0;
			}
		}
	}

	private int readTotal(Connection conn) throws SQLException
	{
		try (PreparedStatement ps =
				conn.prepareStatement("SELECT SUM(total) FROM product_sales"))
		{
			try (ResultSet rs = ps.executeQuery())
			{
				return rs.next() ? rs.getInt(1) : 0;
			}
		}
	}

	private void showQuantity(int itemNo, int quantity)
	{
		JLabel label = quantityLabels.get(Integer.valueOf(itemNo));
		if (label != null)
		{
			label.setText("Selected " + quantity);
		}
	}

	private void showTotal(int total)
	{
		totalLabel.setText(total + " tk");
	}
}
