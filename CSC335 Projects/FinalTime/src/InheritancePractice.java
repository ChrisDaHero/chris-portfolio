import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

// practice for inheritance
public class InheritancePractice {
	
	public abstract class animals
	{
		protected String animalName;
		protected int weight;
		protected Double price;
		
		public animals(String animalName, int weight, Double price, int height)
		{
			this.animalName = animalName;
			this.weight = weight;
			this.price = price;	
		}
		
		public abstract double getAnimalPrice();
		public abstract boolean willBuy();
		public abstract double animalWeight();
		public abstract String animalName();
	}
	
	
	public class Ostrich extends animals{

		public Ostrich(String animalName, int weight, Double price, int height) {
			super(animalName, weight, price, height);
			// TODO Auto-generated constructor stub
		}

		@Override
		public double getAnimalPrice() {
			return price;
		}

		@Override
		public boolean willBuy() {
			if (getAnimalPrice() < 4000.0)
			{
				return true;
			}
			
			else
			{
				return false;
			}
			
		}

		@Override
		public double animalWeight() {
			return weight;
			
		}

		@Override
		public String animalName() {
			return animalName;
		}
		
	}
	
	
	
	@Test
	public void test()
	{
		animals ostrich = new Ostrich("Frank", 100, 5000.0, 9);
		assertEquals(ostrich.animalName(), "Frank");
		System.out.println(ostrich.getAnimalPrice());
		assertEquals(ostrich.willBuy(), false);
		
		
		
	}
	
	

	
	
	


}
