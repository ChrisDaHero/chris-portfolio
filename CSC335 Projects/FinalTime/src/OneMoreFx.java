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

public class OneMoreFx extends Application {

	public static void main(String[] args) {
		launch(args);
	}
	
	BorderPane coolPane = new BorderPane(); // pane for the whole thing
	TextField quantityField = new TextField();
	TextField priceField = new TextField()
;	TextArea coolArea = new TextArea();
	Label quantityLabel = new Label();
	Label priceLabel = new Label();
	Label subTotal = new Label();
	Label  actualMoney = new Label();
	Double total = 0.0;
	
	
	

	@Override
	public void start(Stage stage) throws Exception {
		layoutGUI();
		registerListeners();
		Scene coolScene = new Scene(coolPane, 500, 500);
		stage.setTitle("Cash Register");
		stage.setScene(coolScene);
		stage.show();
		
		
	}
	
	
	
	public void layoutGUI()
	{
		VBox vBox = new VBox();
		HBox quantityBox = new HBox();
		HBox priceBox = new HBox();
		HBox totalBox = new HBox();
		
		quantityBox.setSpacing(30);
		quantityBox.getChildren().addAll(quantityLabel, quantityField);
		
		priceBox.setSpacing(30);
		priceBox.getChildren().addAll(priceLabel, priceField);
		
		totalBox.setSpacing(30);
		totalBox.getChildren().addAll(subTotal, actualMoney);
		
		quantityLabel.setText("Quantity");
		priceLabel.setText("Price");
		subTotal.setText("Sub total");
		actualMoney.setText("0.00");
		
		vBox.setSpacing(10);
		vBox.getChildren().addAll(quantityBox, priceBox, totalBox);
		
		coolPane.setLeft(vBox);
		coolPane.setRight(coolArea);

	}
	
	
	public void registerListeners()
	{
			
		
		priceField.setOnAction(priceTime -> {
			String coolq = quantityField.getText();
			String coolp = priceField.getText();
			
			double dq = Double.parseDouble(coolq);
			double dp = Double.parseDouble(coolp);
			
			double ff = dq * dp;
			String coolFinalStringAmount = Double.toString(ff);
			
			
			total += ff;
			String evenMore = Double.toString(total);
			
			
			coolArea.appendText(coolq + "@" + coolp + " = " + ff);
			coolArea.appendText("\n");
			
			actualMoney.setText(evenMore);
			
			quantityField.clear();
			priceField.clear();
			
			
			
		});
		
	}
	
	

}
