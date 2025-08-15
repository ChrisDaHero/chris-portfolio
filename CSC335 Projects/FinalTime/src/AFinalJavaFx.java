import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class AFinalJavaFx extends Application {
		
		
		public static void main(String[] args) {
			launch(args);
		}
		
		BorderPane coolPane = new BorderPane(); // pane for the whole thing
		Button coolButton = new Button();
		TextField coolField = new TextField();
		TextArea coolArea = new TextArea();
		Label coolLabel = new Label();
		TextArea secondArea = new TextArea();
		Label secondLabel = new Label();
		Label moneyLabel = new Label();
		Button superButton = new Button();
		
		

		@Override
		public void start(Stage stage) throws Exception {
			layoutGUI();
			registerListeners();
			Scene coolScene = new Scene(coolPane, 1000, 1000);
			stage.setTitle("Test For stuff");
			stage.setScene(coolScene);
			stage.show();
			
			
		}
		
		
		
		public void layoutGUI()
		{
			HBox coolHBox = new HBox(); // create H and V boxes and set the spacing
			VBox coolVBox = new VBox();
			coolHBox.setSpacing(20);
			coolVBox.setSpacing(20);
			
			
			secondLabel.setText("Current Money: $ " );
			moneyLabel.setText("0.00");
			superButton.setText("Press this button something else cool will happen");
			HBox secondaryHBox = new HBox();
			secondaryHBox.getChildren().addAll(secondLabel, moneyLabel);
			
			coolVBox.getChildren().addAll(superButton, coolField, secondArea, secondaryHBox); // add textfield and textarea
			
			coolLabel.setText("press the button something cool will happen");
			coolButton.setText("I am the button I will make something cool appear");
			coolArea.setMaxSize(500, 500);
			coolHBox.getChildren().addAll(coolLabel, coolButton, coolArea); // just want the button to make something happen
			
			
			coolPane.setTop(coolHBox);
			coolPane.setBottom(coolVBox);		
		}
		
		
		public void registerListeners()
		{
			coolArea.setDisable(true);
			secondArea.setDisable(true);
			
			coolButton.setOnAction(buttonPress -> {
				String currText = coolArea.getText();
				coolArea.setText(currText + "|");
					
			});
			
		
			coolField.setOnAction(enterPress -> {
				String currField = coolField.getText();
				
				coolField.clear();
				Double doubleCurr = Double.parseDouble(currField);
				
				Double addMoney = doubleCurr + Double.parseDouble(moneyLabel.getText());
				
				moneyLabel.setText(addMoney.toString());
					
			});
			
			superButton.setOnAction(superButton -> {
				
			
				
			});
			
			
			
			
			
			
		}
		
		
		
		



}
