package views_controllers;

import javafx.scene.control.Alert;
/**
 * This is the beginning of one view of a Tic Tac Toe game using
 * two TextField objects and one TextArea. The other two views
 * of ButtonView and DrawingView follow the same structure as this.
 * 
 * @author Rick Mercer and Chris Pena 
 */
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import model.OurObserver;
import model.TicTacToeGame;

public class TextAreaView extends BorderPane implements OurObserver {

	private TicTacToeGame theGame;
	private Label rowLabel = new Label(" row");
	private Label colLabel = new Label(" col");
	private Button enterButton = new Button("Make Move");
	private TextField rowField = new TextField(" ");
	private TextField colField = new TextField(" ");
	private TextArea coolArea = new TextArea(" ");
	EventHandler<ActionEvent> buttonClick = new buttonClick();
	private MenuBar menuBar = new MenuBar();

	public TextAreaView(TicTacToeGame theModel) {

		theGame = theModel;
		initializePanel();
	}

	private void initializePanel() {
		enterButton.setDisable(false);
		coolArea = new TextArea();
		coolArea.setStyle("-fx-border-color: blue; border-width: 10;");
		Font font = new Font("Courier New", 32);
		coolArea.setFont(font);
		coolArea.setEditable(false);
		coolArea.setMaxHeight(200);
		coolArea.setText(theGame.toString());

		rowField.setMaxWidth(50);
		colField.setMaxWidth(50);

		VBox rowBox = new VBox(5, rowLabel, rowField);
		VBox colBox = new VBox(5, colLabel, colField);

		HBox inputBox = new HBox(50, rowBox, colBox);

		this.setLeft(inputBox);
		this.setCenter(enterButton);
		this.setBottom(coolArea);
		enterButton.setOnAction(buttonClick);
	}
	
	
		

	private class buttonClick implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent action) {
			int row = Integer.parseInt(rowField.getText().trim());
			int col = Integer.parseInt(colField.getText().trim());
			rowField.clear();
			colField.clear();

			if (row < 0 || row > 2 || col < 0 || col > 2 || theGame.available(row, col) == false) {
				enterButton.setText("Invalid Move");
			}

			else {
				theGame.humanMove(row, col, false);
				
				

				if (!theGame.stillRunning())
				{
					
					if (theGame.didWin('X')) {
						Alert alert = new Alert(AlertType.INFORMATION);
						alert.setHeaderText("X wins!");
						alert.showAndWait();

					}

					else if (theGame.didWin('O')) {
						Alert alert = new Alert(AlertType.INFORMATION);
						alert.setHeaderText("O wins!");
						alert.showAndWait();
					} else {

						Alert alert = new Alert(AlertType.INFORMATION);
						alert.setHeaderText("It's a tie!");
						alert.showAndWait();
					}
					
				}
				else
				{
					enterButton.setText("Make Move");
				}
				
			}
			

		}

	}

	// This method is called by Observable's notifyObservers()
	@Override
	public void update(Object observable) {
		coolArea.setText(theGame.toString());
		
	}
}