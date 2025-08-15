
public class Fruit {
	public abstract class fruit
	{
		protected int cost;
		protected int ounces;
		
		public fruit(int cost, int ounces)
		{
			this.cost = cost;
			this.ounces = ounces;	
		}
		
		public abstract String growsOn();
		public abstract Boolean isLowCalorie();
		public abstract Double costPerOunce();
		
		
		
	}
	
	
	public class Apple extends fruit
	{
		public Apple(int cost, int ounces)
		{
			super(cost, ounces);
		}

		@Override
		public String growsOn() {
			return "Apples grow on trees";
			
		}

		@Override
		public Boolean isLowCalorie() {
			if (ounces <= 10)
			{
				return true;
			}
			
			else
			{
				return false;
			}
		}

		@Override
		public Double costPerOunce() {
			Double fcost = (double) (cost / ounces);
			return fcost;
		}
		
	}
	
	public class Grape extends fruit
	{
		public Grape(int cost, int ounces)
		{
			super(cost, ounces);
		}
		
		@Override
		public String growsOn()
		{
			return "Grapes grow on vine";
		}
		
		@Override
		public Boolean isLowCalorie() {
			if (ounces <= 10)
			{
				return true;
			}
			
			else
			{
				return false;
			}
		}

		@Override
		public Double costPerOunce() {
			Double fcost = (double) (cost / ounces);
			return fcost;
		}
		
	}
	
	

}
