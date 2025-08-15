package controller_view;

import java.util.Scanner;

import model.BlackJackGame;
import model.Player;
import model.Rank;

public class BlackJackConsole {
	private static double balance = 10000;

	// Initializes the game
	public static void main(String[] args) {
		// Introduce game
		gamePrompts();
		BlackJackGame game = new BlackJackGame();
		gameLoop(game);
		printEndRanking();
	}

	private static void gamePrompts() {
		System.out.println("Welcome to Blackjack!");
		System.out.println("Have some fun and gamble your life away!");
	}

	private static void gameLoop(BlackJackGame game) {
		Scanner userIn = new Scanner(System.in);
		
		Player you = game.getPlayer(1);
		// int counter = 0; // counts the times we go around

		Boolean splitHand = false;

		// Get bets
		// Changed this to function to later accommodate for getting AI bets as well
		getBets(userIn, you);
		game.printDealerCard(); // Print dealer card
		insuranceHandling(game, userIn, you);

		// Loop till Blackjack, Stay, or Bust
		while (!you.getStatus()) {
			game.print();
			while (splitHand == true) {
				game.print();
				if (you.getPlayerHand().size() == 1) {
					game.playerHit(you);
				}

				String input = "";

				if (you.getPoints() <= 21) {
					if (you.getPlayerHand().size() == 2) {
						System.out.printf("\nYou are currently at %d, would you like to hit, stay, double, or split?\n",
								game.getPlayer(1).getPoints());
					} else {
						System.out.printf("\nYou are currently at %d, would you like to hit, stay, or split?\n",
								game.getPlayer(1).getPoints());
					}
					input = userIn.next();
				} else {
					you.stay();
				}

				if (input.equals("hit")) {
					game.playerHit(you);

					if (you.splitHandComplete() == true) {
						splitHand = false;
					}
				} else if (input.equals("stay")) {
					you.stay();

					if (you.splitHandComplete() == true) {
						splitHand = false;
					}
				} else if (input.equals("double")) {
					game.playerDoubleDown(you);
				} else if (input.equals("split")) {
					splitHand = true;
					you.split();
				} else {
					System.out.println("Invalid input. Please enter hit, stay, or split.");
				}
			}

			if (you.getMultipleHand().size() != 0) {
				game.getDealer().checkWinner();
				balance = game.getPlayer(1).getBalance();

				// Ask the player if they want to play again
				System.out.println("\nDo you want to play again? (yes or no)");
				String playAgain = userIn.next();

				if (playAgain.equals("yes")) {
					// Restart the game loop
					for (int i = 0; i < 5; i++) {
						System.out.println("\n"); // Clear console kinda haha
					}
					reset(you, game);
				}
			}

			// To Check for splitting
			if (you.getPlayerHand().get(0).getValue() == you.getPlayerHand().get(1).getValue()) {
				if (you.getPlayerHand().size() == 2) {
					System.out.printf("\nYou are currently at %d, would you like to hit, stay, double, or split?",
							game.getPlayer(1).getPoints());
				} else {
					System.out.printf("\nYou are currently at %d, would you like to hit, stay, or split?",
							game.getPlayer(1).getPoints());
				}

				System.out.println();
				String input = userIn.next();

				if (input.equals("hit")) {
					game.playerHit(you);
				} else if (input.equals("stay")) {
					you.stay();
				} else if (input.equals("split")) {
					splitHand = true;
					you.split();
				} else if (input.equals("double")) {
					game.playerDoubleDown(you);
				} else {
					System.out.println("Invalid input. Please enter hit, stay, or split.");
				}
			} else {
				// Automatic black jack
				if (you.getPoints() == 21 && you.getPlayerHand().size() == 2) {
					System.out.printf("\nYou are currently at %d, you got an automatic black jack!",
							game.getPlayer(1).getPoints());
					you.stay();
				} else {
					if (you.getPlayerHand().size() == 2) {
						System.out.printf("\nYou are currently at %d, would you like to hit, stay or double?",
								game.getPlayer(1).getPoints());
					} else {
						System.out.printf("\nYou are currently at %d, would you like to hit or stay?",
								game.getPlayer(1).getPoints());
					}

					System.out.println();
					splitHand = false;
					String input = userIn.next();

					if (input.equals("hit")) {
						game.playerHit(you);
					} else if (input.equals("stay")) {
						you.stay();
					} else if (input.equals("split")) {
						splitHand = true;
						you.split();
					} else if (input.equals("double")) {
						game.playerDoubleDown(you);
					} else {
						System.out.println("Invalid input. Please enter hit or stay.");
					}
				}

			}
		}

		game.getDealer().checkWinner();
		balance = game.getPlayer(1).getBalance();

		// Ask the player if they want to play again
		System.out.println("\nDo you want to play again? (yes or no)");
		String playAgain = userIn.next();

		if (playAgain.equals("yes")) {
			// Restart the game loop
			for (int i = 0; i < 5; i++) {
				System.out.println("\n"); // Clear console kinda haha
			}
			reset(you, game);
		}
		userIn.close(); // Close the scanner to prevent resource leak
	}

	private static void reset(Player player, BlackJackGame game) {
		player.resetStay();
		player.resetBust();
		player.resetSplit();
		player.resetBettingAmount();
		player.getSavedHands().clear();
		player.getMultipleHand().clear();
		game.getDealer().playAgain();
		gameLoop(game);
	}

	private static void getBets(Scanner userIn, Player player) {
		// Get bet amounts
		System.out.println("\nYour current cash is $" + balance);
		System.out.println("\nHow much would you like to bet?? ");
		int bet = userIn.nextInt();
		player.setBalance(balance);
		player.setBet(bet);
		balance -= bet;
	}

	private static void insuranceHandling(BlackJackGame game, Scanner userIn, Player player) {
		// For insurance. You either get it first or not
		if (game.getDealer().getDealersFirst().getRank() == Rank.ACE) {
			System.out.println("\nWould you like to pay for insurance? (yes or no)");
			String input = userIn.next();

			if (input.equals("yes") || input.equals("Yes")) {
				// Here he would reveal his cards to see if he had an automatic black jack
				if (game.getDealer().dealerBlackJack()) {
					int insuranceBalance = (int) (player.getBettingAmount() / 2);
					player.insuranceWin(insuranceBalance);

					System.out.println("Dealer has Blackjack!");
					player.deposit();

					System.out.println("\nDo you want to play again? (yes or no)");
					String playAgain = userIn.next();

					if (playAgain.equals("yes")) {
						// Restart the game loop
						reset(player, game);
					}
				} else {
					int insuranceBalance = (int) (player.getBettingAmount() / 2);
					player.insuranceLoss(insuranceBalance); // First payment
				}
			}
		}
	}

	private static void printEndRanking() {
		System.out.println("Thanks for playing!");
		System.out.println("Final balance: $" + balance);
		if (balance < 0) {
			System.out.println("You Have earned a F Rank");
			System.out.println("The MOB is after you!!!!");
		} else if (balance >= 10000 && balance <= 29000) {
			System.out.println("You Have earned a D Rank");
			System.out.println("Didn't lose much or win much. Ok Gambler");
		} else if (balance > 29000 && balance <= 39000) {
			System.out.println("You Have earned a C Rank");
			System.out.println("Didn't lose much or win much. So-So Gambler");
		} else if (balance > 39000 && balance <= 49000) {
			System.out.println("You Have earned a B Rank");
			System.out.println("You GO Gambler!!!!!");
		} else if (balance > 49000 && balance <= 59000) {
			System.out.println("You Have earned a A Rank");
			System.out.println("GAMBLING MANIAC");
		} else if (balance > 59000) {
			System.out.println("You Have earned a S Rank");
			System.out.println("GAMBLING GOD");
		}
	}
}

	