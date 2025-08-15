import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class DrawingAnimationEtchSketch extends Application {
	 public static void main(String[] args) {

		    launch(args);

		  }

		 

		  private GraphicsContext gc;

		  private boolean drawing = false;

		  private double oldX, oldY;

		 

		   @Override

		  public void start(Stage primaryStage) throws Exception {

		    BorderPane window = new BorderPane();

		    Canvas canvas = new Canvas(800, 600);

		    window.setCenter(canvas);

		    window.setTop(new Label("  Etch a sketch"));

		    registerHandlers(window, canvas);

		      Scene scene = new Scene(window, 800, 600);

		    primaryStage.setScene(scene);

		    primaryStage.show();

		  }

		 

		  private void registerHandlers(BorderPane window, Canvas canvas) {

		    gc = canvas.getGraphicsContext2D();

		    gc.setLineWidth(5);

		 

		    window.setOnMousePressed(event -> {

		      drawing = !drawing;

		      oldX = event.getSceneX();

		      oldY = event.getSceneY();

		    });

		   

		    window.setOnMouseMoved(event -> {

		      if (drawing) {

		        double currentX = event.getSceneX();

		        double currentY = event.getSceneY();

		        gc.strokeLine(oldX, oldY, currentX, currentY);

		        oldX = currentX;

		        oldY = currentY;

		      }

		    });

		  }



		

}

