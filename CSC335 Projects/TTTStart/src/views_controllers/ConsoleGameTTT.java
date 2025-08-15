package views_controllers;

import java.util.Scanner;
import model.TicTacToeGame;

/**
 * This is the console view of Tic Tac Toe!
 * 
 * @author Chris Pena
 */

public class ConsoleGameTTT {
	static Scanner coolScan = new Scanner(System.in);

	public static void main(String[] main) {
		TicTacToeGame newGame = new TicTacToeGame();

		while (newGame.stillRunning()) {
			System.out.print("Enter row and column:");
			int currentRow = coolScan.nextInt();
			int currentCol = coolScan.nextInt();
			if (newGame.available(currentRow, currentCol) == false)
			{
				System.out.println("Square taken, try again.");
			}
			newGame.humanMove(currentRow, currentCol, false);
			System.out.println(newGame.toString());
			System.out.println(" ");
		}

		if (newGame.didWin('X')) {
			System.out.println(newGame.toString());
			System.out.println(" ");
			System.out.println("X wins!");

		}

		else if (newGame.didWin('O')) {
			System.out.println(newGame.toString());
			System.out.println(" ");
			System.out.println("O wins!");
		} else {
			System.out.println(newGame.toString());
			System.out.println(" ");
			System.out.println("It's a tie!");
		}

	}

}
