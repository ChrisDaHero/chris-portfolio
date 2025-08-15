/*
 * This is a simple event-driven GUI that displays how 
 * often the button has been clicked. It is included here
 * as an example to help with TemperatureConverterGUI.java.
 * 
 * @author Rick Mercer
 */
package view_controller;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ClickCountGUI extends Application {

  private Button clickMe = new Button("Count: 0");
  private int clicks = 0;

  public static void main(String[] args) {
    launch();
  }

  @Override
  public void start(Stage stage) {
    GridPane window = new GridPane();

    EventHandler<ActionEvent> buttonHandler = new ButtonHandler();
    clickMe.setOnAction(buttonHandler);
    window.setHgap(10);
    window.setVgap(10);
    window.add(clickMe, 1, 1);
   
    Scene scene = new Scene(window, 100, 50);
    stage.setScene(scene);
    stage.show();
  }

  private class ButtonHandler implements EventHandler<ActionEvent> {
   
    @Override
    public void handle(ActionEvent event) {
      clicks++;    
      clickMe.setText("Count: " + clicks);
    }
  }
}