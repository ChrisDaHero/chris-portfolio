/**
 * Rick suggests, the IntermediateAI first check to stop a win of the opponent, 
 * then look for its own win. If neither is found, select any other open
 * spot randomly. You may use any other strategy as long as it beats RandomAI.
 * 
 * @authors Rick Mercer and Chris Pena
 */
package model;
import java.util.Random;

public class IntermediateAI  implements TicTacToeStrategy {

  @Override
  public OurPoint desiredMove(TicTacToeGame theGame) {
    OurPoint potentialBlock = blockMove(theGame);
    if (potentialBlock != null)
    {
    	return potentialBlock;
    }
    
    OurPoint potentialWin = winningMove(theGame); // then calls win method
	if (potentialWin != null) {
		return potentialWin;
	}
	return randomMove(theGame); // if all else fails find a random spot
  }
  
  private OurPoint blockMove(TicTacToeGame theGame)
  {
	  char[][] theBoard = theGame.getTicTacToeBoard();
		for (int row = 0; row < 3; row++) { // loops through all rows
			for (int col = 0; col < 3; col++) { // loops through all columns
				if (theBoard[row][col] == '_') { // finds an empty spot
					theBoard[row][col] = 'X'; // turns that empty spot into an 'X' char
					if (theGame.didWin('X')) { // if it leads to victory for opponent
						theBoard[row][col] = '_'; // reset spot
						return new OurPoint(row, col); // return new blocking position
					}
					theBoard[row][col] = '_'; // otherwise reset the spot anyways
				}
			}
		}
		return null; // Avoid a compile time error
	}
	private OurPoint winningMove(TicTacToeGame theGame) {
		char[][] theBoard = theGame.getTicTacToeBoard();
		for (int row = 0; row < 3; row++) { // loops through rows
			for (int col = 0; col < 3; col++) { // loops through columns
				if (theBoard[row][col] == '_') { // if spot is empty
					theBoard[row][col] = 'O'; // turn it into a 'O' symbol
					if (theGame.didWin('O')) { // if you win
						theBoard[row][col] = '_'; // reset spot
						return new OurPoint(row, col); // return winning spot
					}
					theBoard[row][col] = '_'; // otherwise reset spot for next check
				}
			}
		}
		return null; // Avoid a compile time error
	}
	private OurPoint randomMove(TicTacToeGame theGame) {
		while (true) {
			Random rn = new Random();
			int row = rn.nextInt((2 - 0) + 1) + 0; // randomly choose between 0 and 2
			int col = rn.nextInt((2 - 0) + 1) + 0; // here too
			if (theGame.available(row, col)) { // if spot is available will return otherwise will loop
				return new OurPoint(row, col);
			}
		}
	}
}


