package Class;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Single place where the PetFinder database connection is configured.
 *
 * PetFinder can run against either database:
 *
 *   H2     - a file-based database that needs no installation and no server.
 *            This is the default, so a fresh clone runs straight away.
 *   Oracle - the database the project was originally built on. Point
 *            db.properties at it and everything behaves exactly as before.
 *
 * Settings come from a "db.properties" file in the folder the app is launched
 * from; see db.properties.example. No password is hardcoded here, so the source
 * is safe to publish.
 */
public class Conn
{
	public static final String URL;
	public static final String USER;
	public static final String PASSWORD;

	/** True when running on the zero-setup embedded database. */
	public static final boolean EMBEDDED;

	private static boolean driverReady = false;
	private static boolean schemaReady = false;

	static
	{
		Properties props = new Properties();
		// Defaults: an H2 database file called petfinder.mv.db next to the app.
		props.setProperty("db.url", "jdbc:h2:./petfinder");
		props.setProperty("db.user", "petfinder");
		props.setProperty("db.password", "");

		File file = new File("db.properties");
		if (file.isFile())
		{
			InputStream in = null;
			try
			{
				in = new FileInputStream(file);
				props.load(in);
			}
			catch (Exception e)
			{
				System.err.println("Warning: could not read db.properties (" + e.getMessage() + "). Using defaults.");
			}
			finally
			{
				if (in != null)
				{
					try { in.close(); } catch (Exception ignored) { }
				}
			}
		}

		URL = props.getProperty("db.url");
		USER = props.getProperty("db.user");
		PASSWORD = props.getProperty("db.password");
		EMBEDDED = URL != null && URL.startsWith("jdbc:h2:");
	}

	/**
	 * Opens a new database connection, creating the tables the first time if they
	 * are not there yet. The caller closes it, ideally with try-with-resources.
	 */
	public static Connection open() throws SQLException
	{
		ensureDriverLoaded();
		Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);

		if (!schemaReady)
		{
			Schema.createIfMissing(connection);
			schemaReady = true;
		}
		return connection;
	}

	/** Kept for older call sites; behaves exactly like open(). */
	public static Connection getConnection() throws SQLException
	{
		return open();
	}

	/** The JDBC driver class matching the configured URL. */
	private static String driverFor(String url)
	{
		if (url == null)          return null;
		if (url.startsWith("jdbc:h2:"))     return "org.h2.Driver";
		if (url.startsWith("jdbc:oracle:")) return "oracle.jdbc.OracleDriver";
		return null;   // some other database - let JDBC auto-discovery handle it
	}

	/**
	 * Makes sure the right JDBC driver is on the classpath. Without this the app
	 * fails with a bare "No suitable driver found", which tells the user nothing.
	 */
	private static void ensureDriverLoaded() throws SQLException
	{
		if (driverReady)
		{
			return;
		}

		String driver = driverFor(URL);
		if (driver == null)
		{
			driverReady = true;   // nothing to pre-load
			return;
		}

		try
		{
			java.lang.Class.forName(driver);
			driverReady = true;
		}
		catch (ClassNotFoundException e)
		{
			String jar = EMBEDDED ? "h2.jar" : "ojdbc8.jar";
			throw new SQLException(
				"The JDBC driver " + driver + " is not on the classpath.\n\n"
				+ "PetFinder needs " + jar + " in the project folder.\n"
				+ (EMBEDDED
					? "Run setup.bat (Windows) or setup.sh (Linux/macOS) to download it."
					: "Download it from Oracle and put it next to run.bat.")
				+ "\n\nAlso make sure you are starting the app with run.bat / run.sh\n"
				+ "rather than \"java Start\", which leaves the jars out.", e);
		}
	}

	/**
	 * Turns a database failure into a message that is useful to a human.
	 * Use this when showing an error in a dialog.
	 */
	public static String explain(Throwable t)
	{
		if (t == null)
		{
			return "Unknown database error.";
		}

		String message = t.getMessage() == null ? t.toString() : t.getMessage();

		if (message.contains("No suitable driver"))
		{
			return "Could not talk to the database because the JDBC driver is missing.\n\n"
				+ "Start the app with run.bat (Windows) or run.sh (Linux/macOS), which puts\n"
				+ "the driver jars on the classpath.";
		}
		if (message.contains("ORA-01017") || message.contains("Wrong user name or password"))
		{
			return "The database rejected the username or password in db.properties.\n\n" + message;
		}
		if (message.contains("ORA-00942") || (message.contains("Table") && message.contains("not found")))
		{
			return "A required table is missing.\n\n"
				+ "PetFinder normally creates its tables automatically. If you are on Oracle\n"
				+ "and the account cannot create tables, run schema.sql manually.\n\n" + message;
		}
		if (message.contains("Connection refused") || message.contains("ORA-12541")
			|| message.contains("IO Error") || message.contains("ORA-12514"))
		{
			return "Could not reach the database at " + URL + ".\n\n"
				+ "Check that it is running and that the URL in db.properties is correct.\n\n"
				+ "Tip: delete db.properties to fall back to the built-in H2 database,\n"
				+ "which needs no server at all.\n\n" + message;
		}
		return message;
	}
}
