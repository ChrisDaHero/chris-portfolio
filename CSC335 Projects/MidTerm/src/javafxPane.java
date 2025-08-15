import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

public class javafxPane extends Application {

    private Button clickmeplease = new Button("Click Me");
    private Button clickCounter = new Button("0");
    private Canvas canvas;
    private GraphicsContext gc;
    private double lastLinePositionX = 10; // Initial x-coordinate
    private double lastLinePositionY = 10; // Initial y-coordinate

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        layOut(stage);
        registerListeners();
    }

    private void layOut(Stage stage) {
        BorderPane artPane = new BorderPane();
        canvas = new Canvas(300, 200);
        gc = canvas.getGraphicsContext2D();

      

        artPane.setTop(clickmeplease);
        artPane.setBottom(clickCounter);
        artPane.setCenter(canvas);

        stage.setScene(new Scene(artPane));
        stage.show();
    }

    private void registerListeners() {
        clickmeplease.setOnAction(e -> {
            lastLinePositionX += 10; // Increment X-coordinate for the new line
            drawInCanvas(lastLinePositionX, lastLinePositionY);
            int clickCount = Integer.parseInt(clickCounter.getText());
			clickCount ++;
			clickCounter.setText(Integer.toString(clickCount));
            
            
            
        });
    }

    private void drawInCanvas(double xPos, double yPos) {
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);

        gc.strokeLine(xPos, yPos, xPos, yPos + 10); // Draws a vertical line
    }
}