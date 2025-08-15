package model;

import java.util.ArrayList;

public class Player {
	private double balance;
	private int points;
	private int splitPoints;
	private Boolean stay;
	private Boolean bust1 = null;
	private Boolean bust2 = null;

	private Boolean splitHandDone = false;

	private double bettingAmount;
	private double splitBettingAmount;

	private int index = 0; // THis is for indexing into our multiple Split Hands.

	private ArrayList<Card> playerHand = new ArrayList<Card>(2);
	private ArrayList<Card> splitHand = new ArrayList<Card>(2);

	private ArrayList<ArrayList<Card>> multipleSplitHands = new ArrayList<ArrayList<Card>>(16); // Code to add split
																								// hands

	// Hands that have been split and stayed so we can go through each one to
	// compare to dealer
	private ArrayList<ArrayList<Card>> savedHands = new ArrayList<ArrayList<Card>>();

	public Player(Card card1, Card card2) {
		balance = 10000;
		playerHand.add(card1);
		playerHand.add(card2);
		stay = false;
		bust1 = false;
		getValueOfHand();
	}

	public void setCards(Card card1, Card card2) {
		playerHand.set(0, card1);
		playerHand.set(1, card2);

		playerHand.subList(2, playerHand.size()).clear();
	}

	public void clearCards() {
		stay = false;
		playerHand.clear();
		playerHand = new ArrayList<Card>(2);
		savedHands.clear();
	}

	public void setBet(double amount) {
		bettingAmount = amount;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	// Initial cards
	public void getValueOfHand() {
		int numOfAces = 0;

		points = 0;

		for (Card card : playerHand) {
			points += card.getValue();
			if (card.getRank() == Rank.ACE) {
				numOfAces++;
			}
		}

		for (int i = 0; i < numOfAces; i++) {
			if (points + 10 <= 21) {
				points += 10;
			} else {
				break;
			}
		}
	}

	public void getValueOfSplitHand() {
		int numOfAcesSplit = 0;
		splitPoints = 0;
		if (splitHand.size() != 0) {
			for (Card card : splitHand) {
				splitPoints += card.getValue();
				if (card.getRank() == Rank.ACE) {
					numOfAcesSplit++;
				}
			}
		}

		if (splitHand.size() != 0) {
			for (int i = 0; i < numOfAcesSplit; i++) {
				if (splitPoints + 10 <= 21) {
					splitPoints += 10;
				} else {
					break;
				}
			}
		}
	}

	public ArrayList<Card> getPlayerHand() {
		return playerHand;
	}

	public ArrayList<Card> getSplitHand() {
		return splitHand;
	}

	// If player didn't split, leave the second parameter a null.
	public void hit(Card card) {

		playerHand.add(card);

		getValueOfHand();

		if (points > 21) {
			//System.out.println("\nYou Bust!");
			lose();
			bust1 = true;

			if (index >= 0 && index < multipleSplitHands.size() && multipleSplitHands.get(index) != null) {
				points = 0;
				stay = false;
				setCurrentHand(index);
				splitHandDone = false;
				index++;
				// bust1 = false;
			} else {
				stay = true;
				splitHandDone = true;
				index = 0;
				// bust1 = false;
			}

			if (savedHands.size() != 0) {
				bust1 = false;
			}
		}
	}

	public void stay() {
		if (index >= 0 && index < multipleSplitHands.size() && multipleSplitHands.get(index) != null) {
			points = 0;
			savedHands.add(playerHand);
			setCurrentHand(index);
			stay = false;
			splitHandDone = false;
			index++;
		} else {
			stay = true;
			splitHandDone = true;
			resetBust();
			savedHands.add(playerHand);
			index = 0;
		}
	}

	public void blackJack() {
		if (points == 21) {
			balance += (bettingAmount * 2);

			//System.out.println("\nPlayer has won black jack! You get double your bet! New Balance: $" + balance);
			//System.out.printf("\nCurrent Hand %s", getPlayerHand());
			//System.out.printf(" Hand Value: %d", getPoints());
		}
	}

	public void win() {
		if (points == 21) {
			balance += (bettingAmount * 2);
		} else {
			balance += bettingAmount;
		}

	//	System.out.println("\nPlayer has won!!!!" + " New Balance: $" + balance);
	//	System.out.printf("\nCurrent Hand %s", getPlayerHand());
	//	System.out.printf(" Hand Value: %d", getPoints());
	}

	public void lose() {
		balance -= bettingAmount;
	//	System.out.println("\nPlayer has lost..." + " New Balance: $" + balance);
	//	System.out.printf("\nCurrent Hand %s", getPlayerHand());
	//	System.out.printf(" Hand Value: %d", getPoints());
	}

	public void splitLose() {
		balance -= bettingAmount;
	}

	public void tie() {
	//	System.out.println("\nGame ended in tie." + " New Balance: $" + balance);
	//	System.out.printf("\nCurrent Hand %s", getPlayerHand());
	//	System.out.printf(" Hand Value: %d", getPoints());
	}

	public void resetStay() {
		stay = false;
	}

	public void resetBust() {
		bust1 = false;
	}

	public void resetSplit() {
		splitHandDone = false;
	}

	public void resetBettingAmount() {
		bettingAmount = 0;
	}

	public void setCurrentHand(int index) {
		int numOfAces = 0;
		points = 0;

		if (index >= 0 && index < multipleSplitHands.size()) {
			playerHand = multipleSplitHands.get(index);
			for (Card card : playerHand) {
				points += card.getValue();
				if (card.getRank() == Rank.ACE) {
					numOfAces++;
				}
			}

			for (int i = 0; i < numOfAces; i++) {
				if (points + 10 <= 21) {
					points += 10;
				} else {
					break;
				}
			}
		} else {
			System.out.println("Invalid hand index.");
		}
	}

	public void setSavedHand(int index) {
		int numOfAces = 0;
		points = 0;

		if (index >= 0 && index < savedHands.size()) {
			playerHand = savedHands.get(index);
			for (Card card : playerHand) {
				points += card.getValue();
				if (card.getRank() == Rank.ACE) {
					numOfAces++;
				}
			}

			for (int j = 0; j < numOfAces; j++) {
				if (points + 10 <= 21) {
					points += 10;
				} else {
					break;
				}
			}
		} else {
			System.out.println("Invalid hand index.");
		}
	}

	// If stay or bust is true, then player should not have any other button
	// options, if false,
	// then go ahead and play
	public Boolean getStatus() {
		if (stay || bust1) {
			return true;
		} else if (bust2 != null && bust2) {
			return true;
		}

		return false;
	}

	public void insuranceWin(int insurance) {
		balance += insurance;
	}

	public void insuranceLoss(int insurance) {
		balance -= insurance;
	}

	public void split() {
		// Check if the player has enough balance to split
		if (playerHand.size() != 2 || playerHand.get(0).getValue() != playerHand.get(1).getValue()) {
			System.out.println("Cannot split your hand.");
		}

		// Check if the player has reached the maximum number of splits
		if (multipleSplitHands.size() >= 16) {
			System.out.println("You have reached the maximum number of splits.");
		}

		// Deduct the betting amount for the split 
		// balance -= bettingAmount;

		// Create a new hand for the split
		ArrayList<Card> newHand = new ArrayList<>(2);
		newHand.add(playerHand.remove(1)); // Remove the second card from the original hand and add it to the new hand

		// Add the new hand to the list of split hands
		multipleSplitHands.add(newHand);

		System.out.println("Split hand added. Total split hands: " + multipleSplitHands.size());
	}

	public void bust() {
		bust1 = true;
	}

	public Boolean getBust() {
		return bust1;
	}

	public double getBettingAmount() {
		return bettingAmount;
	}

	public double getBalance() {
		return balance;
	}

	public int getPoints() {
		return points;
	}

	public int getSplitPoints() {
		return splitPoints;
	}

	public void deposit() {
		balance += bettingAmount;
	}

	public void withdraw() {
		balance -= bettingAmount;
	}

	public String toString() {
		String starter = "$" + balance + " - ";
		for (int i = 0; i < playerHand.size(); i++) {
			starter += playerHand.get(i).toString() + " ";
		}

		return starter;
	}

	public String toStringSplit() {
		String starter = "$" + balance + " - ";
		for (int i = 0; i < splitHand.size(); i++) {
			starter += splitHand.get(i).toString() + " ";
		}

		return starter;
	}

	public ArrayList<ArrayList<Card>> getMultipleHand() {
		return multipleSplitHands;
	}

	public int getMultipleHandSize() {
		return multipleSplitHands.size();
	}

	public ArrayList<ArrayList<Card>> getSavedHands() {
		return savedHands;
	}

	public Boolean splitHandComplete() {
		return splitHandDone;
	}
	
}

	