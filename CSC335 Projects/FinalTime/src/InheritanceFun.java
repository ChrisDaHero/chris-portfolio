


public class InheritanceFun {
	public abstract class BankAccount
	{
		protected String name;
		protected double balance;
		
		public BankAccount(String name, double balance)
		{
			this.name = name;
			this.balance = balance;
		}
		
		
		public abstract double getBalance();
		public abstract void deposit(double amount);
		public abstract void withdraw(double amount);
	}
	
	public class RegularAccount extends BankAccount
	{

		public RegularAccount(String name, double balance) {
			super(name, balance);
			// TODO Auto-generated constructor stub
		}

		@Override
		public double getBalance() {
			return balance;
		}

		@Override
		public void deposit(double amount) {
			balance += amount;
			
		}

		@Override
		public void withdraw(double amount) {
			balance -= amount;
			
		}
		
	}
	
	
	public class SafeAccount extends BankAccount
	{

		public SafeAccount(String name, double balance) {
			super(name, balance);
			
		}

		@Override
		public double getBalance() {
			return balance;
		}

		@Override
		public void deposit(double amount) {
			balance += amount;
			
			
		}

		@Override
		public void withdraw(double amount) {
			if (getBalance() >= amount)
			{
				balance -= amount;
			}
			
			
		}
		
	}
	
	

}
