package view_controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;

import model.DiceTray;

/**
 * This class will simulate a game of boggle directly into the console!
 * 
 * @author Chris Pena
 */

public class BoggleConsole {
	private DiceTray testTray;
	ArrayList<String> listWords = new ArrayList<>();
	ArrayList<String> validWords = new ArrayList<>();
	ArrayList<String> invalidWords = new ArrayList<>();
	ArrayList<String> dictionaryWords = new ArrayList<>();
	ArrayList<String> validDictionary = new ArrayList<>();

	private int pointSystem = 0;
	private int wordMissedCount = 0;
	private int wordFoundCount = 0;
	Scanner coolScan = new Scanner(System.in);

	private static final char[] Potential_Sides1 = { 'L', 'R', 'Y', 'T', 'T', 'E', 'V', 'T', 'H', 'R', 'W', 'E', 'E',
			'G', 'H', 'W', 'N', 'E', 'S', 'E', 'O', 'T', 'I', 'S', 'A', 'N', 'A', 'E', 'E', 'G', 'I', 'D', 'S', 'Y',
			'T', 'T', 'O', 'A', 'T', 'T', 'O', 'W', 'M', 'T', 'O', 'I', 'C', 'U', 'A', 'F', 'P', 'K', 'F', 'S', 'X',
			'L', 'D', 'E', 'R', 'I', 'H', 'C', 'P', 'O', 'A', 'S', 'E', 'N', 'S', 'I', 'E', 'U', 'Y', 'L', 'D', 'E',
			'V', 'R', 'Z', 'N', 'R', 'N', 'H', 'L', 'N', 'M', 'I', 'H', 'U', 'Q', 'O', 'B', 'B', 'A', 'O', 'J' };

	public static void main(String[] args) {
		BoggleConsole boggleConsole = new BoggleConsole();
		boggleConsole.createValidWords();
		boggleConsole.introAndCollection();
		boggleConsole.wordFilter();
		boggleConsole.pointCalculator();
		boggleConsole.wordsFound();
		boggleConsole.epilogue();

	}

	// this method creates a random char[][] simulating the 16 die roll and returns it 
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

	// this method provides the intro portion of the boggle game!
	private void introAndCollection() {
		System.out.println("Play one game of Boggle:");
		testTray = new DiceTray(createRandomBoard());
		System.out.println(" ");
		displayDiceTray();
		System.out.println("Enter lower case words or press ZZ to quit! Press enter twice to see results!: ");

		while (true) {
			String potentialWord = coolScan.nextLine();
			if (potentialWord.isEmpty()) {
				break;
			}

			String[] words = potentialWord.split("\\s+");
			for (String word : words) {
				if (!word.equalsIgnoreCase("ZZ")) {
					listWords.add(word);
				}

				else {
					break;
				}
			}

		}

	}

	// this method will filter through all the words and see if they are valid then send valid and 
	// invalid words to their own arrays!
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

	// this method is a calculator which will check all the words and increment based on 
	// word length!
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
		System.out.println("Your score: " + pointString);

	}

	// this method prints out the portion of the game which displays the words found 
	// and the incorrect words! 
	private void wordsFound() {
		System.out.println("Words you found:");
		System.out.println("---------------");
		System.out.println("---------------");
		for (String word : validWords) {
			System.out.println(word);
		}

		System.out.println(" ");
		System.out.println(" ");

		System.out.println("Incorrect words:");
		System.out.println("---------------");
		System.out.println("---------------");
		for (String word : invalidWords) {
			System.out.println(word);
		}
	}

	// this will display the random game board
	private void displayDiceTray() {
		char[][] board = testTray.getBoard();
		for (int r = 0; r < DiceTray.SIZE; r++) {
			for (int c = 0; c < DiceTray.SIZE; c++) {
				String conversion = String.valueOf(board[r][c]);
				if (conversion.contains("Q")) {
					System.out.print(" " + "Qu" + " ");
				} else {
					System.out.print(" " + conversion + " ");

				}

			}
			System.out.println();
			System.out.println();
		}
		System.out.println();
	}

	// this will create an arraylist which has all the words in the dictionary!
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

	// this will provide an epilogue to the game which gives the final output to your game of 
	// boggle!
	private void epilogue() {

		for (String word : dictionaryWords) {
			if (testTray.found(word) == true) {
				validDictionary.add(word);
				wordMissedCount++;
			}
		}

		int finalMissed = wordMissedCount - wordFoundCount;
		String finalCount = Integer.toString(finalMissed);
		System.out.println("You could have found " + finalCount + " more words.");
		System.out.println("The computer found all of your words plus these:");
		System.out.println("---------------");
		System.out.println("---------------");

		int lineCount = 8;
		for (int i = 0; i < validDictionary.size(); i++) {
			System.out.print(validDictionary.get(i) + " ");

			if ((i + 1) % lineCount == 0) {
				System.out.println();
			}
		}

	}

}