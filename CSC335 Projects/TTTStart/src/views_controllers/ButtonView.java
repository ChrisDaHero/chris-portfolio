package views_controllers;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import model.OurObserver;
import model.TicTacToeGame;

/**
 * This is the button view of Tic Tac Toe!
 * 
 * @author Chris Pena
 */

public class ButtonView extends BorderPane implements OurObserver {

	private TicTacToeGame theGame;
	private Label makeMove = new Label("                Click buttons to make a move");
	private Button zeroZero;
	private Button zeroOne;
	private Button zeroTwo;
	private Button oneZero;
	private Button oneOne;
	private Button oneTwo;
	private Button twoZero;
	private Button twoOne;
	private Button twoTwo;
	private VBox verticalBox = new VBox();
	private EventHandler<ActionEvent> buttonHandler = new ButtonHandler();

	public ButtonView(TicTacToeGame theModel) {
		theGame = theModel;
		initializePanel();
		theGame.addObserver(this);
	}

	private void initializePanel() {
		this.setBottom(makeMove);
		createGrid();
		this.setCenter(verticalBox);
		verticalBox.setAlignment(Pos.CENTER);
	}

	private void createGrid() {
		Font font = new Font("Courier New", 32);

		// create nine buttons and give them a font
		zeroZero = createButton(0, 0, font);
		zeroOne = createButton(0, 1, font);
		zeroTwo = createButton(0, 2, font);
		oneZero = createButton(1, 0, font);
		oneOne = createButton(1, 1, font);
		oneTwo = createButton(1, 2, font);
		twoZero = createButton(2, 0, font);
		twoOne = createButton(2, 1, font);
		twoTwo = createButton(2, 2, font);

		createTicTacToeGrid();
	}

	private Button createButton(int row, int col, Font font) {
		// create multiple buttons and register them to the button handler
		Button button = new Button();
		button.setMinSize(50, 50);
		button.setFont(font);
		button.setOnAction(buttonHandler);
		button.setUserData(new int[] { row, col });
		return button;
	}

	private void createTicTacToeGrid() {
		// use an HBox and VBox to add buttons to a 3x3 grid
		HBox rowZero = new HBox(zeroZero, zeroOne, zeroTwo);
		HBox rowOne = new HBox(oneZero, oneOne, oneTwo);
		HBox rowTwo = new HBox(twoZero, twoOne, twoTwo);

		rowZero.setAlignment(Pos.CENTER);
		rowOne.setAlignment(Pos.CENTER);
		rowTwo.setAlignment(Pos.CENTER);

		verticalBox.getChildren().addAll(rowZero, rowOne, rowTwo);
		verticalBox.setAlignment(Pos.CENTER);
	}

	private class ButtonHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent event) {
			if (theGame.stillRunning()) {
				Button clickedButton = (Button) event.getSource();
				int[] userData = (int[]) clickedButton.getUserData();
				int row = userData[0];
				int col = userData[1];

				if (theGame.available(row, col)) {
					theGame.humanMove(row, col, false); // Make a human move
				}
			}
		}
	}

	private void updateButtonLabel(Button button, char value) {
		button.setText(String.valueOf(value));
	}

	@Override
	public void update(Object theObserved) {
		// update each button after each update to observer!
		char[][] board = theGame.getTicTacToeBoard();
		updateButtonLabel(zeroZero, board[0][0]);
		updateButtonLabel(zeroOne, board[0][1]);
		updateButtonLabel(zeroTwo, board[0][2]);
		updateButtonLabel(oneZero, board[1][0]);
		updateButtonLabel(oneOne, board[1][1]);
		updateButtonLabel(oneTwo, board[1][2]);
		updateButtonLabel(twoZero, board[2][0]);
		updateButtonLabel(twoOne, board[2][1]);
		updateButtonLabel(twoTwo, board[2][2]);

		// Update the makeMove label based on the game state
		if (theGame.stillRunning()) {
			makeMove.setText("                                   Make your move!");
		} else if (theGame.didWin('X')) {
			makeMove.setText("                                     You win!");
		} else if (theGame.didWin('O')) {
			makeMove.setText("                                     Computer wins!");
		} else {
			makeMove.setText("                                     It's a tie!");
		}
	}

}
