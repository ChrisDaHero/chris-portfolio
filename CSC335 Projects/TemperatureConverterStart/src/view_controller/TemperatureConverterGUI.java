package view_controller;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import model.TemperatureConverter;

/*-
 * This program that allows the user to enter a Celsius temperature
 * and show the Fahrenheit difference (and visa versa).  See the 
 * homework under the Assignment tab labeled " 
 * 
 * Programmer: Rick Mercer
 * 
 * VM Arguments assuming you installed JavaFX 21.0.1, You could have 19 or 20.
 * Or copy and paste the VM argument from a working VM argument
 * Remember to unclick the top box so you can see the window
 * 
 * Windows
 * --module-path&nbsp;"C:\Program Files\javafx-sdk-21.0.1\lib" --add-modules javafx.controls,javafx.media
 * 
 * Mac
 * --module-path /Applications/javafx-sdk-21.0.1/lib --add-modules javafx.controls,javafx.media
 * 
 */
public class TemperatureConverterGUI extends Application {

  public static void main(String[] args) {
    launch(args);
  }

  // Warnings exist until added to the GridPane
  private GridPane gridpane;
  private Label celsius = new Label("     Celsius");
  private TextField textCelcius = new TextField("");
  private Label fahrenheit = new Label("Fahrenheit");
  private TextField textFahrenheit = new TextField("");
  private GridPane pane;

  @Override
  public void start(Stage stage) {
    // The main entry point into this program
    stage.setTitle("CtoF FtoC");

    // Keep start small by partitioning this class into functions
    layoutGUI();
    registerHandlers();

    // Put the pane in a sized Scene and show the GUI
    // The next line will throw an Exception until pane is initialized
    Scene scene = new Scene(gridpane, 240, 85); // 240 pixels wide, 85 pixels tall
    stage.setScene(scene);
    // Run the app:
    stage.show();
  }

  private void layoutGUI() {
    // TODO: Layout the GUI to appear like the screen shot in the Assignment
    // specification under the Assignments tab. Don't use column 0 or row 0.
    // Consider using setHGap and setVGap.
   gridpane = new GridPane();
   gridpane.setHgap(5);
   gridpane.setVgap(5);
   
   gridpane.add(celsius, 1, 1);
   gridpane.add(textCelcius, 2, 1);
   gridpane.add(fahrenheit, 1, 2);
   gridpane.add(textFahrenheit, 2, 2);
   
   
 
  }

  private void registerHandlers() {
    // TODO: Register the two event handlers 
	  textCelcius.setOnAction(e -> convertCelsiusToFahrenheit());
	  textFahrenheit.setOnAction(e -> convertFahrenheitToCelsius());
  }
  


  // TODO: Write two event handlers that implement EventHandler<ActionEvent>
  // You will need Double.parseDouble(String) and TextField's getText() and
  // setText() in both handle methods.  This code could be shorter with lambdas 
  // to be covered in a later class.
  
  private void convertCelsiusToFahrenheit()
  {
	  try {
		  double celsiusValue = Double.parseDouble(textCelcius.getText());
		  double fahrenheitValue = TemperatureConverter.CtoF(celsiusValue);
		  textFahrenheit.setText(String.format("%.1f", fahrenheitValue));
	  } catch(NumberFormatException e)
	  {
		  textFahrenheit.setText("Invalid Input");
				  
	  }
  }
  
  private void convertFahrenheitToCelsius()
  {
	  try {
		  double fahrenheitValue = Double.parseDouble(textFahrenheit.getText());
	      double celsiusValue = TemperatureConverter.FtoC(fahrenheitValue);
	      textCelcius.setText(String.format("%.1f", celsiusValue));
		  
	  } catch(NumberFormatException e)
	  {
		  textCelcius.setText("Invalid Input");
	  }
	  
	  
  }

}



