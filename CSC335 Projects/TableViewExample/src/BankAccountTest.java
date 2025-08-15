import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;


public class BankAccountTest {
  
  @Test
  public void testWithdraw() {
    BankAccount anAccount = new BankAccount("Casey", 100.00);
    assertEquals(100.00, anAccount.getBalance(), 0);
    assertEquals("Casey", anAccount.getID());
    anAccount.withdraw(60.00);
    assertEquals(40.00, anAccount.getBalance(), 0.001);
    anAccount.deposit(1.23);
    assertEquals(41.23, anAccount.getBalance(), 0.001); 
  }

  @Test
  public void testDeposit() {
    BankAccount anAccount = new BankAccount("Jo", 100.00);
    anAccount.deposit(55.55);
    assertEquals("Testing withdraw ", 155.55, anAccount.getBalance(), 1e-7);
  }

  @Test
  public void testCompareTo() {
    BankAccount acct1 = new BankAccount("Jo", 100.00);
    BankAccount acct2 = new BankAccount("Bo", 200.00);

    assertTrue(acct1.compareTo(acct2) > 0);
    assertTrue(acct2.compareTo(acct1) < 0);
    BankAccount searchAccount = new BankAccount("Jo", -999.99);
    assertTrue(acct1.compareTo(searchAccount) == 0);

  }

}