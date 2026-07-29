package Class;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Creates PetFinder's tables the first time the app runs.
 *
 * Without this, a new user had to find schema.sql and run it by hand before
 * anything worked - and the most common symptom of forgetting was the shop
 * buttons silently doing nothing, because product_sales had no rows to update.
 *
 * The DDL below sticks to types that both Oracle and H2 accept (VARCHAR, INT,
 * DECIMAL) so the same statements work on either database.
 */
public final class Schema
{
	private Schema() { }

	/** Creates any table that is missing. Existing tables and data are left alone. */
	public static void createIfMissing(Connection conn) throws SQLException
	{
		if (!tableExists(conn, "user_info"))
		{
			execute(conn,
				"CREATE TABLE user_info ("
				+ "  username VARCHAR(50) PRIMARY KEY,"
				+ "  password VARCHAR(100) NOT NULL,"
				+ "  email    VARCHAR(100),"
				+ "  phone    VARCHAR(20),"
				+ "  gender   VARCHAR(10),"
				+ "  address  VARCHAR(200))");
			System.out.println("PetFinder: created table user_info");
		}

		if (!tableExists(conn, "admin"))
		{
			execute(conn,
				"CREATE TABLE admin ("
				+ "  username VARCHAR(50) PRIMARY KEY,"
				+ "  password VARCHAR(100) NOT NULL)");
			insertAdmin(conn, "admin", "changeme");
			System.out.println("PetFinder: created table admin (login admin / changeme)");
		}

		if (!tableExists(conn, "product_sales"))
		{
			execute(conn,
				"CREATE TABLE product_sales ("
				+ "  item_no    INT PRIMARY KEY,"
				+ "  item_name  VARCHAR(50),"
				+ "  unit_price DECIMAL(10,2) DEFAULT 0 NOT NULL,"
				+ "  quantity   INT DEFAULT 0 NOT NULL,"
				+ "  total      DECIMAL(12,2) DEFAULT 0 NOT NULL)");
			seedProducts(conn);
			System.out.println("PetFinder: created table product_sales with 18 products");
		}

		if (!conn.getAutoCommit())
		{
			conn.commit();
		}
	}

	/**
	 * Both Oracle and H2 fold unquoted names to upper case, but check lower case
	 * too so the app also works against databases that do not.
	 */
	private static boolean tableExists(Connection conn, String table) throws SQLException
	{
		DatabaseMetaData meta = conn.getMetaData();
		String[] candidates = { table.toUpperCase(), table.toLowerCase() };

		for (int i = 0; i < candidates.length; i++)
		{
			ResultSet rs = null;
			try
			{
				rs = meta.getTables(null, null, candidates[i], new String[] { "TABLE" });
				if (rs.next())
				{
					return true;
				}
			}
			finally
			{
				if (rs != null)
				{
					try { rs.close(); } catch (SQLException ignored) { }
				}
			}
		}
		return false;
	}

	private static void execute(Connection conn, String sql) throws SQLException
	{
		try (Statement statement = conn.createStatement())
		{
			statement.execute(sql);
		}
	}

	private static void insertAdmin(Connection conn, String username, String password) throws SQLException
	{
		try (PreparedStatement ps =
				conn.prepareStatement("INSERT INTO admin (username, password) VALUES (?, ?)"))
		{
			ps.setString(1, username);
			ps.setString(2, password);
			ps.executeUpdate();
		}
	}

	/**
	 * The shop pages only ever UPDATE product_sales, never INSERT, so these 18
	 * rows have to exist. Item numbers match the Food, Grooming and Toys pages.
	 */
	private static void seedProducts(Connection conn) throws SQLException
	{
		Object[][] products = {
			{ Integer.valueOf(1),  "Cat Food",        Integer.valueOf(800)  },
			{ Integer.valueOf(2),  "Dog Food",        Integer.valueOf(1000) },
			{ Integer.valueOf(3),  "Fish Food",       Integer.valueOf(400)  },
			{ Integer.valueOf(4),  "Bird Food",       Integer.valueOf(250)  },
			{ Integer.valueOf(5),  "Rabbit Food",     Integer.valueOf(500)  },
			{ Integer.valueOf(6),  "Treat Food",      Integer.valueOf(1300) },
			{ Integer.valueOf(7),  "Roller",          Integer.valueOf(350)  },
			{ Integer.valueOf(8),  "Spray",           Integer.valueOf(400)  },
			{ Integer.valueOf(9),  "Bath Tool",       Integer.valueOf(800)  },
			{ Integer.valueOf(10), "Shampoo",         Integer.valueOf(500)  },
			{ Integer.valueOf(11), "Nail Cutter Kit", Integer.valueOf(650)  },
			{ Integer.valueOf(12), "Versatile Tool",  Integer.valueOf(1200) },
			{ Integer.valueOf(13), "Dog Toy",         Integer.valueOf(900)  },
			{ Integer.valueOf(14), "Bird Ball",       Integer.valueOf(100)  },
			{ Integer.valueOf(15), "Bird Ring",       Integer.valueOf(450)  },
			{ Integer.valueOf(16), "Cat Toy",         Integer.valueOf(300)  },
			{ Integer.valueOf(17), "Rabbit Toy Set",  Integer.valueOf(1200) },
			{ Integer.valueOf(18), "Dog Chew Toy",    Integer.valueOf(500)  }
		};

		String sql = "INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) "
		           + "VALUES (?, ?, ?, 0, 0)";

		try (PreparedStatement ps = conn.prepareStatement(sql))
		{
			for (int i = 0; i < products.length; i++)
			{
				ps.setInt(1, ((Integer) products[i][0]).intValue());
				ps.setString(2, (String) products[i][1]);
				ps.setInt(3, ((Integer) products[i][2]).intValue());
				ps.executeUpdate();
			}
		}
	}
}
