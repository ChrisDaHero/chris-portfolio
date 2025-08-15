import java.text.NumberFormat;

public class BankAccount {
  // Instance variables that every BankAccount object will maintain
  private String ID;
  private String balanceAsString;
  private Double balance;

  // Need these two getters
  public String getID() {
    return ID;
  }

  public String getBalanceAsString() {
    balanceAsString = toString();
    return balanceAsString;
  }
  
  public String toString() {
    NumberFormat nf = NumberFormat.getCurrencyInstance();
    return nf.format(balance);
  }

  
  public double getBalance() {
    return balance;
  }


  
  public BankAccount(String initID, double initBalance) {
    ID = initID;
    balance = initBalance;
  } 
  
 
  public void deposit(double depositAmount) {
    balance = balance + depositAmount;
  }
 
  public boolean withdraw(double withdrawalAmount) {
    boolean result = true;
    if ((withdrawalAmount <= balance) && (withdrawalAmount > 0.0))
      balance = balance - withdrawalAmount;
    else
      result = false;
    balanceAsString = toString();
    return result;
  }

  public int compareTo(BankAccount other) {
    String leftID = this.getID();
    String rightID = other.getID();
    return leftID.compareTo(rightID);
  }

  public boolean equals(Object argument) {
    if (argument instanceof BankAccount)
      return (this.compareTo((BankAccount) argument) == 0);
    else
      return false;
  }

} // end class BankAccount