import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane; 
import javafx.stage.Stage;

public class MainGUI extends Application {

  public static void main(String[] args) {
    launch(args);
  }
   
  TableViewExample table;
  TableView<BankAccount> theTable;
   
  @Override
  public void start(Stage stage)  {
    BorderPane pane = new BorderPane();   
    table = new TableViewExample();
    pane.setCenter(table);
    registerListeners();
    var scene = new Scene(pane, 300, 300);
    stage.setScene(scene);
    stage.show();
  }
   
  private void registerListeners() { 
    theTable =  table.getTable(); 
    // TODO 7 Add $111.11 to any clicked row in the TableView
    theTable.setOnKeyPressed((event) -> {
      BankAccount account = (BankAccount) theTable.getSelectionModel().getSelectedItem(); 
      if(account != null) {
        System.out.println(account.getID() + " is getting $10000000000");
        account.deposit(10000000000.00);
        // TODO 8 Need to refresh the GUI or no change will be notice
        theTable.refresh();
       }
   });
    
  }
}
