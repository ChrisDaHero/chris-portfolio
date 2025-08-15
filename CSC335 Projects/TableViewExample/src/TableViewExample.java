import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

// TODO 0
// An instance of this class will be in MainGUI
// Open the list of TODOs in Eclipse with
//   Window > Show View > Task List
public class TableViewExample extends BorderPane {

  // TODO 1 Set up a table of BankAccounts and connect an
  // ArrayList<BankAccount> to an observable list that
  // will later be set in a TableView
  private static TableView<BankAccount> table;
  private static ObservableList<BankAccount> bankAccounts = FXCollections.observableArrayList();

  @SuppressWarnings("unchecked")
  public TableViewExample() {

    final Label label = new Label("BankAccount List");
    label.setFont(new Font("Arial", 20));
    this.setTop(label);

    // Create a new TableView of BankAccounts
    table = new TableView<BankAccount>();

    // TODO 2 Create two columns
    TableColumn<BankAccount, String> name = new TableColumn<>("Name");
    TableColumn<BankAccount, String> balance = new TableColumn<>("Balance");

    // TODO 3 This is really weird. Be very careful with IV and getter names
    //
    // To connect BankkAcount instance values to the rows, the argument to
    // PropertyValueFactory must be the name as a private instance variable.
    // The instance variable is returned by a getter method. In BankAccount
    // the arguments the instance variable to be shown in the TableView
    // are be "ID" and "balanceAsString".
    //
    // BankAccount must then have getter methods. These methods must
    // begin with "get" followed by an any upperCase latter. So the
    // names must be something like "getID" and "getBalanceAsString"
    //
    // Therefore, we need the following things in class BankAccount:
    //
    // public class BankAccount {
    // private String ID;
    // private String balanceAsString;
    // private Double balance;
    //
    // // Need these two getters the begin with "get"
    // // followed by an upper case letter:
    // public String getID() {
    // return ID;
    // }
    //
    // public String getBalanceAsString() {
    // // In this example, I had to store a String into the
    // // instance variable 'balanceAsString' before returning.
    // balanceAsString = toString();
    // return balanceAsString;
    // }
    //
    // public String toString() {
    // NumberFormat nf = NumberFormat.getCurrencyInstance();
    // return nf.format(balance);
    // }
    //

    // Connect the values to be shown with the Column with setCellValueFactory
    name.setCellValueFactory(new PropertyValueFactory<BankAccount, String>("ID"));
    balance.setCellValueFactory(new PropertyValueFactory<BankAccount, String>("balanceAsString"));

    // TODO 4
    // Set the observable list bankAccounts as the model for the TableView.
    // Now any change to bankAccounts will be updated in the tableView
    table.setItems(bankAccounts);

    // Get the columns to fill their container, if short, you will see a third
    // column start
    name.setMinWidth(148);
    balance.setMinWidth(150);

    // TODO 5 Put the columns into TableView
    table.getColumns().addAll(name, balance);
    // and grow the ArrayList of BankAccounts
    addAllBankAccounts();

    this.setCenter(table);
    // You can now send the same messages as to a ListView like
    // getSelectionModel().getSelectedItem();
    // TODO 7 See MainGUI.java's eventHandler
  }

  private static void addAllBankAccounts() {
    bankAccounts.add(new BankAccount("Kim", 100.0));
    bankAccounts.add(new BankAccount("Chris", 222.22));
    bankAccounts.add(new BankAccount("Dakota", 5410.00));
    bankAccounts.add(new BankAccount("Casey", 333.33));
    bankAccounts.add(new BankAccount("Harper", 2345.67));
    bankAccounts.add(new BankAccount("Riley", 0.00));
  }

  // TODO 6 Let the data and table be available to MainGUI.java
  public ObservableList<BankAccount> getList() {
    return bankAccounts;
  }

  public TableView<BankAccount> getTable() {
    return table;
  }
}