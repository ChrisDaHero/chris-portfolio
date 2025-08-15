package model;

import java.util.ArrayList;

public class BlackJackGame {
	private Dealer dealer;
	private ArrayList<Player> players;
	private Player you;

	// Initializing the black jack game
	public BlackJackGame() {
		initializeGame();
	}

	public void initializeGame() {
		dealer = new Dealer();
		//players = dealer.players;
		//you = getPlayer(1);
	} 
	
	public void init()
	{
		players = dealer.players;
		you = getPlayer(1);
	}

	// Checks to see if the game is still running or if it should stop
	public boolean isRunning() {
		return !allPlayersFinished();
	}

	// Checks to see if all players have finished
	public boolean allPlayersFinished() {
		for (Player player : players) {
			if (!player.getStatus()) {
				return false; // At least one player hasn't finished their turn
			}
		}
		return true; // All players have finished their turns
	}

	// Hits for the player and gives the player a card
	public void playerHit(Player player) {
		Card distributed = dealer.giveCard();
		player.hit(distributed);
	}
 
	// For double down
	public void playerDoubleDown(Player player) {
		player.setBet(player.getBettingAmount() * 2);
		playerHit(player);
		if (player.getPoints() <= 21) {
			player.stay();
		}
	}

	// Prints out the current hand of the player
	public void print() {
		for (int i = 0; i < players.size(); i++) {
			Player current = players.get(i);
		//	System.out.printf("\nCurrent Hand %s", current.getPlayerHand());
			current.getValueOfHand();
		//	System.out.printf(" Hand Value: %d", current.getPoints());
			System.out.println();
		}
	}

	// Prints the dealer's first card
	public void printDealerCard() {
		System.out.printf("\nDealer Card: %s", dealer.getDealersFirst());
	}

	// Returns the list of players
	public ArrayList<Player> getPlayerList() {
		return players;
	}

	// Gets the player
	public Player getPlayer(int i) {
		return players.get(i - 1);
	}

	// Allows to access the dealer so we can get the dealer functions
	public Dealer getDealer() {
		return dealer;
	}
	
	
}
