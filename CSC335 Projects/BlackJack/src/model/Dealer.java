package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional;
import java.util.Scanner;

import ArtificialIntelligence.AI;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;

public class Dealer {
	ArrayList<Card> deck;

	// Player Items
	private int index1;
	private int index2;
	public ArrayList<Player> players;
	private int numOfPlayers;

	// AI items
	private int AI1;
	private int AI2;
	private ArrayList<AI> AIs;
	private int numOfAIs;
	private String difficulty;

	
	
	
	// Dealer Items
	private int index1D;
	private int index2D;
	private ArrayList<Card> dealerHand = new ArrayList<Card>(2);

	// Initializes the game and the players with private methods
	public Dealer() {
		
	}
	
	public void initialize()
	{
		deck = new ArrayList<Card>(52);
		initDeck();
		shuffleCards();

		initPlayers();
		handOutCards();
		dealerHandOut();
		
	}
	
	public void playAgain()
	{
		deck = new ArrayList<Card>(52);
		initDeck();
		shuffleCards();
		
		//initPlayers();
		handOutCards();
		dealerHandOut();

	}

	// Starts up new players and tracks their cards
	private void initPlayers() {
		Scanner scan = new Scanner(System.in);
		//System.out.print("\nHow many players? ");
		//numOfPlayers = scan.nextInt();
		players = new ArrayList<Player>(numOfPlayers);
		
		 //System.out.print("\nHow many AIs would you like? ");
			//numOfAIs = scan.nextInt();
			AIs = new ArrayList<AI>(numOfAIs);

			//System.out.print("\nHow difficult would you like the AIs to be? Hard or Easy? ");
			//difficulty = scan.nextLine();
	}

	// Stars up and puts in a new deck of 52 cards with the all the appropriate
	// values
	private void initDeck() {
		for (Suit suit : Suit.values()) {
			for (Rank rank : Rank.values()) {
				deck.add(new Card(rank, suit));
			}
		}
	}
	
	
	public void setNumOfAIs(int numOfAIs)
	{
		this.numOfAIs = numOfAIs;
	}
	
	public void setDifficulty(String difficulty)
	{
		this.difficulty = difficulty;
	}
	public int getNumOfPlayers()
	{
		return numOfPlayers;
	}

	public int getNumOfAIs()
	{
		return numOfAIs;
	}
	
	public String getDifficulty()
	{
		return difficulty;
	}
	
	public void setNumOfPlayers(int numOfPlayers)
	{
		this.numOfPlayers = numOfPlayers;
	}

	// Shuffles deck
	private void shuffleCards() {
		Collections.shuffle(deck);
	}

	// Hands out the players first two cards
	private void handOutCards() {
		for (int i = 0; i < numOfPlayers; i++) {
			index1 = (int) (Math.random() * deck.size());
			index2 = (int) (Math.random() * deck.size());

			if (index1 == index2)
				index2 = (int) (Math.random() * deck.size()); // In case we get the same values
			if(players.size() == 0)
			{
				players.add(new Player(deck.get(index1), deck.get(index2)));
			}
			else
			{
				players.get(0).setCards(deck.get(index1), deck.get(index2));
			}

			deck.remove(index1);
			deck.remove(index2);
		}
	}

	// Hands out the dealer first two cards
	private void dealerHandOut() {
		dealerHand.clear();
		index1D = (int) (Math.random() * deck.size());
		int index2D;
		
		do {
			index2D = (int) (Math.random() * deck.size()); // just this line lol
		} while (index1D == index2D);

		
		
		dealerHand.add(deck.get(index1D));
		dealerHand.add(deck.get(index2D));
		
		if (index1D > index2D)
		{
			deck.remove(index1D);
			deck.remove(index2D);
		}
		
		else
		{
			deck.remove(index2D);
			deck.remove(index1D);
		}
		
		

		// Checks to see if the dealer has BlackJack and then checks to see if any of
		// the players did in the initial hand out
		int sum = checkDealerTotal();
		if (sum == 21) {
			for (Player player : players) {
				player.blackJack();
			}
			endGame();
		}
	}

	// Gets the dealer's first card to see if it an ace for insurance function
	public Card getDealersFirst() {
		return dealerHand.get(0);
	}
	
	public String getDealersFirstString() {
		return dealerHand.get(0).toString();
	}

	// Once hit is called by player, can use this to get new card from dealer and
	// removes it from the deck
	public Card giveCard() {
		int cardNumb = (int) (Math.random() * deck.size());
		Card newCard = deck.get(cardNumb);
		deck.remove(cardNumb);
		return newCard;
	}

	// Checks to see if there is a winner among the players after they all either
	// stay, or bust.
	public String checkWinner() {
		Boolean checkTime = true;
		for (int i = 0; i < players.size(); i++) {
			// if true then the check stays true, but if one player is not done then it does
			// not move forward
			if (!players.get(i).getStatus() || players.get(i).getBust() == true) {
				checkTime = false;
			}
		}
		if (checkTime) {
			Boolean push = true;
			// If the checkTime is true then it checks if false then it doesn't do anything
			while (push) {
				int sum = checkDealerTotal();
				if (sum < 17) {
					dealerHand.add(giveCard());
				} else if (sum <= 21) {
					for (Player p : players) {
						for(int i = 0; i < p.getSavedHands().size(); i++)
						{
							p.setCurrentHand(i);
							// Checks to see if the player won or not
							if (p.getPoints() == sum) {
								System.out.println(toString());
								p.tie();
							} else if (p.getPoints() < sum) {
								System.out.println(toString());
								p.lose();
							} else if (p.getPoints() > sum) {
								System.out.println(toString());
								if(p.getPoints() == 21)
								{
									p.blackJack();
								}
								else
								{
									p.win();
								}
					
							}

						}

						push = false;
					}
						
				} else { 
					for (Player p : players) {
						for(int i = 0; i < p.getSavedHands().size(); i++)
						{
							p.setCurrentHand(i);
							if(p.getPoints() == 21)
							{
								p.blackJack();
							}
							else
							{
								p.win();
							}
						}
	
					}
					
					push = false;

					return "Dealer bust ._.";
					
					
				}
			}
		}
		return null;
	}
					
						
										

	public int checkDealerTotal() {
		int numOfAces = 0;
		
		int sum = 0;
		for (Card card : dealerHand) {
			int val = card.getValue();
			sum += val;
			if (card.getRank() == Rank.ACE)
			{
				numOfAces++;
			}
		}
		
		for (int i = 0; i < numOfAces; i++)
		{
			if (sum + 10 <= 21)
			{
				sum += 10;
			}
			else
			{
				break;
			}
		}
		return sum;
	}

	// This will be used for the console/GUI reference for when the dealer is
	// finished and distributes the necessary bets
	private void endGame() {
		// If console
		//System.out.println("The dealer has won and has checked the players and distributed all bets.");

		/*
		 * // If GUI Alert alert = new Alert(AlertType.INFORMATION);
		 * alert.setTitle("END GAME");
		 * alert.setHeaderText("The end of the game has been reached.");
		 * alert.setContentText("The dealer has distributed all bets.");
		 * alert.showAndWait();
		 */
	}

	public ArrayList<Card> revealDealerHand() {
		return dealerHand;
	}

	public Boolean dealerBlackJack() {
		int totalValue = 0;
		for (int i = 0; i < dealerHand.size(); i++) {
			totalValue += dealerHand.get(i).getValue();
		}

		if (totalValue == 21) {
			return true;
		}

		return false;
	}

	public String toString() {
		String string = "\nDealer's Hand: ";
		for (int i = 0; i < dealerHand.size(); i++) {
			string += dealerHand.get(i).toString() + " ";
		}
		return string + " Value: " + checkDealerTotal();
	}
	
	
}
