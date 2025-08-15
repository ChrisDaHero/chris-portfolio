import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;


/*

* This is a GUI which implements a well tested GenericSet.

*

* @author Chris G. Pena

*/

public class SetStatsGUI extends Application {
	public static void main(String[] args) {
		launch(args);
	}

	private GridPane gridPane = new GridPane();
	private Label enterHere = new Label("Enter a number");
	private Label maximumLabel = new Label("Max: ");
	private Label minimumLabel = new Label("Min: ");
	private Label averageLabel = new Label("Average: ");
	private TextField enterText = new TextField("");
	private TextArea outputField = new TextArea("");
	private Double maximumDouble = null;
	private Double minimumDouble = null;
	private Double totalDouble = 0.0;
	private Double numberCount = 0.0;
	private MySet<Double> newSet = new MySet<>();

	// method "starts" the GUI
	@Override
	public void start(Stage stage) {
		stage.setTitle("Set Stats");

		layoutTheGUI();
		registerHandlers();

		Scene scene = new Scene(gridPane, 450, 210);
		stage.setScene(scene);
		stage.show();

	}

	// method lays out the design of the GUI 
	private void layoutTheGUI() {
		gridPane = new GridPane();
		gridPane.setHgap(12);
		gridPane.setVgap(12);

		gridPane.add(enterHere, 1, 1);
		enterText.setMaxSize(60, 1);
		gridPane.add(enterText, 2, 1);

		gridPane.add(maximumLabel, 1, 2);

		gridPane.add(minimumLabel, 2, 2);
		gridPane.add(averageLabel, 3, 2);

		Font font = Font.font("Courier New", FontWeight.BOLD, 16);
		outputField.setFont(font);
		outputField.setMaxSize(450, 110);
		outputField.setEditable(false);
		outputField.setWrapText(true);
		gridPane.add(outputField, 1, 4, 3, 1);

	}

	// important method which checks if the number is going to become the max or min
	private void maxMinCheck(Double d) {
		if (maximumDouble == null && minimumDouble == null) {
			maximumDouble = d;
			minimumDouble = d;
			maximumLabel.setText("Max: " + d);
			minimumLabel.setText("Min: " + d);

		}

		else if (d > maximumDouble) {
			maximumDouble = d;
			maximumLabel.setText("Max: " + d);
		}

		else if (d < minimumDouble) {
			minimumDouble = d;
			minimumLabel.setText("Min: " + d);
		}
	}

	// important method which updates the current average of the numbers in the set
	private void averageUpdater(Double d) {
		totalDouble = totalDouble + d;
		Double coolAverage = totalDouble / numberCount;
		averageLabel.setText("Average: " + coolAverage);
	}

	// method which registers the handlers we will be using
	private void registerHandlers() {
		enterText.setOnAction(e -> addNumber());

	}

	// method which adds a number to the set and if it already exists or is invalid 
	// will give you an error message. 
	private void addNumber() {
		try {
			double coolVal = Double.parseDouble(enterText.getText());
			if (newSet.add(coolVal) == true) {
				numberCount += 1;
				outputField.appendText(Double.toString(coolVal) + "  ");
				maxMinCheck(coolVal);
				averageUpdater(coolVal);

			}

			else {
				Alert alert = new Alert(AlertType.INFORMATION);
				alert.setHeaderText(" The set already contains " + enterText.getText());
				alert.showAndWait();
			}

		} catch (NumberFormatException e) {
			Alert alert = new Alert(AlertType.INFORMATION);
			alert.setHeaderText("Invalid number " + enterText.getText());
			alert.showAndWait();
		}

	}

}
