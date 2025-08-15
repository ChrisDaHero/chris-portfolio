import java.util.Vector;
// Second javafx panel focused on drawing since I know its on the midterm and I'm not too good at it
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class AnotherJavaFX extends Application {
	private Image coolImage;
	private Canvas canvas;
	private Point2D point1;
	private Point2D point2;
	// dont think we're gonna have to draw like in the drawing assignment but if we do atleast I have some of the code ready
	
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		// Example on how to draw each shape!!!!
		BorderPane pane = new BorderPane();
		canvas = new Canvas(960, 740);
		Scene scene = new Scene(pane, 960, 740);
		GraphicsContext gc = canvas.getGraphicsContext2D();
		pane.setCenter(canvas);
		timeToDraw(gc);
		
		mouseHandlers(gc, "line");
		stage.setScene(scene);
		stage.show();
	}
	
	
	
	private void timeToDraw(GraphicsContext gc)
	{
		
		// lets draw a line first! 
		Color color = javafx.scene.paint.Color.CRIMSON; // easiest way to choose a color imo
		gc.setStroke(color);
		gc.setLineWidth(4);
		gc.strokeLine(10, 10, 10, -100); // its x1, y1, x2, y2
		
		// now lets draw a rectangle! 
		Color color2 = javafx.scene.paint.Color.DARKBLUE;
		gc.setStroke(color2);
		gc.setFill(color2);
		gc.fillRect(200, 90, 60, 30);
		gc.strokeRect(430, 170, 80, 50);
		
		// now a oval
		
		Color color3 = javafx.scene.paint.Color.CHOCOLATE;
		gc.setStroke(color3);
		gc.setFill(color3);
		gc.fillOval(100, 160, 260, 360);
		gc.strokeOval(50, 50, 50, 50);
		
		// now a picture! 
		coolImage = new Image("file:DAMAN.jpeg");
		gc.drawImage(coolImage, 100, 100, 60, 60);
			
		
		
	}
	
	private void clear(Boolean decider, GraphicsContext gc)
	{

		if(decider == true)
		{
			
			gc.setFill(Color.BEIGE);
			gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
			gc.fillText("It's cleared hahahaha", 20, 40);
			gc.drawImage(coolImage, 100, 100, 100, 100);
			gc.setFill(Color.BLACK);
			gc.fillText("It's cleared hahahaha", 20, 40);
			
		}
		else
		{
			gc.setFill(Color.OLIVE);
			gc.fillText("It's NOT cleared hahahaha", 20, 40);
			
		}
		
		
	}
	
	private void mouseHandlers(GraphicsContext gc, String shape)
	{
		if (shape == "line")
		{
			gc.setFill(Color.BLACK);
			canvas.setOnMousePressed(event -> {
				point1 = new Point2D(event.getX(), event.getY());
			});
			
			canvas.setOnMouseReleased(event -> {
				point2 = new Point2D(event.getX(), event.getY());
				
				
			});
			
			canvas.setOnMouseDragged(event -> {
				
				point2 = new Point2D(event.getX(), event.getY());
				gc.setLineWidth(4);
				gc.strokeLine(point1.getX(), point1.getY(), point2.getX(), point2.getY());
				
			});
			
		}
		
		
	}
	
	
	
	
	
	
		
		
	
}

