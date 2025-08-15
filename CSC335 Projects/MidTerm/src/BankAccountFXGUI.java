import java.text.NumberFormat;

import javafx.application.Application;

import javafx.scene.Scene;

import javafx.scene.control.Button;

import javafx.scene.control.Label;

import javafx.scene.control.TextField;

import javafx.scene.layout.GridPane;

import javafx.stage.Stage;


public class BankAccountFXGUI extends Application{
	public static void main(String[] args)
	{
		launch(args);
	}
	
	 private BankAccount account = new BankAccount("Chris", 100);

	 private Label accountID = new Label(account.getID() + "'s balance:");

	 private Label balance = new Label(account.toString());

	 private TextField input = new TextField();

	 private Button withdraw = new Button("Withdraw");

	 private Button deposit = new Button("Deposit");

	 private GridPane pane;
	 
	 
	 @Override

	  public void start(Stage stage) {

	    layoutGUI();
	    
	    registerListeners();

	    Scene scene = new Scene(pane, 200, 180);

	    stage.setScene(scene);

	    stage.show();

	  }

	 

	  private void layoutGUI() {

	    pane = new GridPane();

	    pane.setHgap(10);

	    pane.setVgap(10);
	    
	    pane.add(accountID, 0, 0); // gridpane works like this with x and y
	    
	    pane.add(balance, 0, 1);
	    
	    pane.add(input, 0, 2);
	    
	    pane.add(withdraw, 0, 3);
	    
	    pane.add(deposit, 0, 4);

	
	  }
	  
	  
	  private void registerListeners()
	  {
		  withdraw.setOnAction(withdrawTime ->  {
			  String coolInput = input.getText();
			  Double moneyWillRemove = Double.parseDouble(coolInput);
			  account.withdraw(moneyWillRemove);
			  balance.setText(account.toString());
			  input.clear();
			   
		  });
		  
		  deposit.setOnAction(withdrawTime ->  {
			  String coolInput = input.getText();
			  Double moneyWillAdd = Double.parseDouble(coolInput);
			  account.deposit(moneyWillAdd);
			  balance.setText(account.toString());
			  input.clear();
			   
		  });
		  
		  
		  
	  }
	

	
}
