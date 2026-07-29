package Frame;

/**
 * The Pet Food page.
 *
 * Layout, database access and navigation all live in ShopPage; this class only
 * declares what is on sale. Item numbers match the rows seeded by schema.sql.
 */
public class Food extends ShopPage
{
	public Food()
	{
		super(new Product[]
		{
			new Product( 1, "Cat Food",      800, "Image/cattfood.png"),
			new Product( 2, "Dog Food",     1000, "Image/dogfood.png"),
			new Product( 3, "Fish Food",     400, "Image/fishfood.png"),
			new Product( 4, "Bird Food",     250, "Image/birdfood.png"),
			new Product( 5, "Rabbit Food",   500, "Image/rabbitfood.png"),
			new Product( 6, "Treat Food",   1300, "Image/treatfood.png")
		});
	}
}
