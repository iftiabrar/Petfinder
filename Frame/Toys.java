package Frame;

/**
 * The Pet Toys page.
 *
 * Layout, database access and navigation all live in ShopPage; this class only
 * declares what is on sale. Item numbers match the rows seeded by schema.sql.
 */
public class Toys extends ShopPage
{
	public Toys()
	{
		super(new Product[]
		{
			new Product(13, "Dog Toy",          900, "Image/dogtoy.png"),
			new Product(14, "Bird Ball",        100, "Image/birdtoy.png"),
			new Product(15, "Bird Ring",        450, "Image/bird2toy.png"),
			new Product(16, "Cat Toy",          300, "Image/cattoy.png"),
			new Product(17, "Rabbit Toy Set",  1200, "Image/rabbittoy.png"),
			new Product(18, "Dog Chew Toy",     500, "Image/dog3toy.png")
		});
	}
}
