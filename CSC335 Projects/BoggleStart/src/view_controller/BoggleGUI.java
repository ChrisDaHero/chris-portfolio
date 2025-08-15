package view_controller;

import java.io.BufferedReader;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import model.DiceTray;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.DiceTray;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

/**
 * This class will simulate a game of boggle in the GUI!
 * 
 * @author Chris Pena
 */

public class BoggleGUI extends Application {
	private DiceTray testTray;
	ArrayList<String> listWords = new ArrayList<>();
	ArrayList<String> validWords = new ArrayList<>();
	ArrayList<String> invalidWords = new ArrayList<>();
	ArrayList<String> dictionaryWords = new ArrayList<>();
	ArrayList<String> validDictionary = new ArrayList<>();

	private int pointSystem = 0;
	private int wordMissedCount = 0;
	private int wordFoundCount = 0;

	private static final char[] Potential_Sides1 = { 'L', 'R', 'Y', 'T', 'T', 'E', 'V', 'T', 'H', 'R', 'W', 'E', 'E',
			'G', 'H', 'W', 'N', 'E', 'S', 'E', 'O', 'T', 'I', 'S', 'A', 'N', 'A', 'E', 'E', 'G', 'I', 'D', 'S', 'Y',
			'T', 'T', 'O', 'A', 'T', 'T', 'O', 'W', 'M', 'T', 'O', 'I', 'C', 'U', 'A', 'F', 'P', 'K', 'F', 'S', 'X',
			'L', 'D', 'E', 'R', 'I', 'H', 'C', 'P', 'O', 'A', 'S', 'E', 'N', 'S', 'I', 'E', 'U', 'Y', 'L', 'D', 'E',
			'V', 'R', 'Z', 'N', 'R', 'N', 'H', 'L', 'N', 'M', 'I', 'H', 'U', 'Q', 'O', 'B', 'B', 'A', 'O', 'J' };

	public static void main(String[] args) {
		launch(args);

	}

	private GridPane gridPane = new GridPane();
	private Label enterWordsLabel = new Label("  Enter lower case words here! (please press enter after word): ");
	private TextArea placeToEnter = new TextArea("");
	private Label refereeLabel = new Label("  Referee says:");
	private TextArea coolOutput = new TextArea("");
	private Label boardLabel = new Label("Board");
	private TextArea boardGame = new TextArea("");
	private Button newGameButton = new Button("New Game");
	private Button endGameButton = new Button("End Game");
	EventHandler<ActionEvent> buttonHandler1 = new ButtonHandler1();
	EventHandler<ActionEvent> buttonHandler2 = new ButtonHandler2();

	@Override

	// this is the start method which does all the required in a game of boggle!
	public void start(Stage stage) {
		stage.setTitle("Boggle!");
		layoutTheGUI();

		Scene scene = new Scene(gridPane, 800, 400);
		stage.setScene(scene);
		stage.show();

	}

	// this method lays out the GUI
	private void layoutTheGUI() {
		gridPane = new GridPane();
		gridPane.setHgap(12);
		gridPane.setVgap(12);

		gridPane.add(newGameButton, 0, 0);
		gridPane.add(endGameButton, 1, 0);
		gridPane.add(enterWordsLabel, 0, 2);
		placeToEnter.setMaxSize(380, 200);
		gridPane.add(placeToEnter, 0, 3);
		coolOutput.setMaxSize(380, 200);
		gridPane.add(refereeLabel, 0, 4);
		gridPane.add(coolOutput, 0, 5);
		gridPane.add(boardLabel, 1, 2);
		boardGame.setMaxSize(380, 800);
		gridPane.add(boardGame, 1, 3);
		Image boggleImage = new Image("file:Boggle.jpg");
		ImageView imageView = new ImageView(boggleImage);
		imageView.setFitWidth(100);
		imageView.setFitHeight(100);
		gridPane.add(imageView, 1, 5);

		boardGame.setEditable(false);
		coolOutput.setEditable(false);
		placeToEnter.setEditable(false);
		newGameButton.setOnAction(buttonHandler1);
		endGameButton.setOnAction(buttonHandler2);

	}

	// this method will return a random board for use in other methods
	private char[][] createRandomBoard() {
		List<Character> dieList = new ArrayList<>();
		for (char side : Potential_Sides1)

		{
			dieList.add(side);
		}

		Collections.shuffle(dieList);

		char[][] finalboard = new char[4][4];
		for (int row = 0, i = 0; row < 4; row++) {
			for (int column = 0; column < 4; column++) {
				finalboard[row][column] = dieList.get(i++);
			}
		}

		return finalboard;

	}

	// this method will display the dice tray when called (in the GUI)
	private void displayDiceTray() {
		testTray = new DiceTray(createRandomBoard());
		char[][] board = testTray.getBoard();
		StringBuilder outputText = new StringBuilder();

		for (int r = 0; r < DiceTray.SIZE; r++) {
			for (int c = 0; c < DiceTray.SIZE; c++) {
				String conversion = String.valueOf(board[r][c]);
				if (conversion.contains("Q")) {
					outputText.append(" " + "Qu" + " ");
				} else {
					outputText.append(" " + conversion + " ");

				}

			}
			outputText.append("\n\n");
		}
		boardGame.appendText(outputText.toString() + "\n");
	}

	// this method will collect all the words in the textarea and add them to the
	// array listWords
	private void wordCollection() {
		String text = placeToEnter.getText();
		String[] lines = text.split("\n");

		for (String word : lines) {
			String[] words = word.trim().split("\\s+");
			listWords.addAll(Arrays.asList(words));
		}
	}

	// this method will filter through the words in listWords and if valid or not
	// add them to
	// separate lists.
	private void wordFilter() {
		for (String word : listWords) {
			if (testTray.found(word) == true && !validWords.contains(word) && dictionaryWords.contains(word)) {
				validWords.add(word);
				wordFoundCount++;
			}

			else {
				invalidWords.add(word);
			}
		}
	}

	// will calculate points when called!
	private void pointCalculator() {
		for (String word : validWords) {
			if (word.length() >= 3 && word.length() <= 4) {
				pointSystem += 1;

			}

			else if (word.length() == 5) {
				pointSystem += 2;

			}

			else if (word.length() == 6) {
				pointSystem += 3;

			}

			else if (word.length() == 7) {
				pointSystem += 5;

			}

			else if (word.length() > 7) {
				pointSystem += 11;

			}
		}

		String pointString = Integer.toString(pointSystem);
		coolOutput.appendText("Your score: " + pointString);
	}

	// will output the necessary words into the "coolOutput" field
	private void wordsFound() {
		coolOutput.appendText("\n" + "Words you found:");
		coolOutput.appendText("\n" + "---------------");
		coolOutput.appendText("\n" + "---------------");
		coolOutput.appendText("\n");
		for (String word : validWords) {
			coolOutput.appendText(word + " ");
		}

		coolOutput.appendText("\n");
		coolOutput.appendText("\n");

		coolOutput.appendText("\n" + "Incorrect words:");
		coolOutput.appendText("\n" + "---------------");
		coolOutput.appendText("\n" + "---------------");
		coolOutput.appendText("\n");
		for (String word : invalidWords) {
			coolOutput.appendText(word + " ");
		}
	}

	// this method will create an array of the words in BoggleWords.txt
	private void createValidWords() {

		try (BufferedReader coolBR = new BufferedReader(new FileReader("BoggleWords.txt"))) {
			String lineByLine;
			while ((lineByLine = coolBR.readLine()) != null) {
				dictionaryWords.add(lineByLine.trim());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	// will be the method which outputs
	private void epilogue() {

		for (String word : dictionaryWords) {
			if (testTray.found(word) == true) {
				validDictionary.add(word);
				wordMissedCount++;
			}
		}

		int finalMissed = wordMissedCount - wordFoundCount;
		String finalCount = Integer.toString(finalMissed);
		coolOutput.appendText("\n" + "You could have found " + finalCount + " more words.");
		coolOutput.appendText("\n" + "The computer found all of your words plus these:");
		coolOutput.appendText("\n" + "---------------");
		coolOutput.appendText("\n" + "---------------");

		int lineCount = 8;
		coolOutput.appendText("\n");
		for (int i = 0; i < validDictionary.size(); i++) {
			coolOutput.appendText(validDictionary.get(i) + " ");

			if ((i + 1) % lineCount == 0) {
				coolOutput.appendText("\n");
			}
		}

	}

	// this method will clear all the necessary arrays and points for future
	// playthroughs
	private void clearArraysPoints() {
		listWords.clear();
		validWords.clear();
		invalidWords.clear();
		validDictionary.clear();
		pointSystem = 0;
		wordMissedCount = 0;
		wordFoundCount = 0;

	}

	private class ButtonHandler1 implements EventHandler<ActionEvent> {

		// this is the method which activates all the necessary actions for the new game
		// button!
		@Override
		public void handle(ActionEvent action) {
			clearArraysPoints();
			boardGame.clear();
			createRandomBoard();
			displayDiceTray();
			coolOutput.clear();
			placeToEnter.clear();
			placeToEnter.setEditable(true);

		}

	}

	private class ButtonHandler2 implements EventHandler<ActionEvent> {

		// this is the method which activates all the necessary actions for the end game
		// button!
		public void handle(ActionEvent action) {
			testTray = new DiceTray(createRandomBoard());
			placeToEnter.setEditable(false);
			wordCollection();
			createValidWords();
			wordFilter();
			pointCalculator();
			wordsFound();
			epilogue();
			clearArraysPoints();

		}
	}

}
