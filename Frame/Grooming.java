package Frame;

/**
 * The Grooming page.
 *
 * Layout, database access and navigation all live in ShopPage; this class only
 * declares what is on sale. Item numbers match the rows seeded by schema.sql.
 */
public class Grooming extends ShopPage
{
	public Grooming()
	{
		super(new Product[]
		{
			new Product( 7, "Roller",            350, "Image/roller.png"),
			new Product( 8, "Spray",             400, "Image/spray.png"),
			new Product( 9, "Bath Tool",         800, "Image/bath.png"),
			new Product(10, "Shampoo",           500, "Image/shampoo.png"),
			new Product(11, "Nail Cutter Kit",   650, "Image/nail.png"),
			new Product(12, "Versatile Tool",   1200, "Image/all.png")
		});
	}
}
