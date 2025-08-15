package ArtificialIntelligence;

import java.util.ArrayList;
import model.*;

public class HardAI implements AI {
	private double balance;
	private int points;
	private int splitPoints;
	private Boolean stay;
	private Boolean bust1 = null;
	private Boolean bust2 = null;

	private double bettingAmount;
	private double splitBettingAmount;

	private int index = 0; // THis is for indexing into our multiple Split Hands.

	private ArrayList<Card> AIHand = new ArrayList<Card>(2);
	private ArrayList<Card> splitAIHand = new ArrayList<Card>(2);
	private ArrayList<ArrayList<Card>> multipleSplitAIHands = new ArrayList<ArrayList<Card>>(8); // Code to add split
																									// hands

	public HardAI(Card card1, Card card2) {
		balance = 10000;
		AIHand.add(card1);
		AIHand.add(card2);
		getValueOfHand();

		if (points > 17 && points <= 21) {
			stay = true;
			bust1 = false;
		} else if (points > 21) {
			stay = false;
			bust1 = true;
		} else {
			stay = false;
			bust1 = false;
		}

		setBet();
	}

	public void setCards(Card card1, Card card2) {
		AIHand.set(0, card1);
		AIHand.set(1, card2);

		AIHand.subList(2, AIHand.size()).clear();
	}

	public void clearCards() {
		stay = false;
		AIHand.clear();
		AIHand = new ArrayList<Card>(2);

		if (splitAIHand.size() > 0) {
			splitAIHand.clear();
			splitAIHand = new ArrayList<Card>(2);
		}

		if (multipleSplitAIHands.size() > 0) {
			multipleSplitAIHands.clear();
			multipleSplitAIHands = new ArrayList<ArrayList<Card>>(8);
		}
	}

	public void setBet() {
		if (balance > 1000) {
			if (points < 10) {
				bettingAmount = 3.5 * balance;
			} else {
				bettingAmount = 1.5 * balance;
			}
		} else if (balance <= 1000) {
			bettingAmount = balance;
		} else {
			bettingAmount = 100;
		}
	}

	// Initial cards
	public void getValueOfHand() {
		int numOfAces = 0;

		points = 0;

		for (Card card : AIHand) {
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

	public void getValueOfSplitAIHand() {
		int numOfAcesSplit = 0;
		splitPoints = 0;
		if (splitAIHand.size() != 0) {
			for (Card card : splitAIHand) {
				splitPoints += card.getValue();
				if (card.getRank() == Rank.ACE) {
					numOfAcesSplit++;
				}
			}
		}

		if (splitAIHand.size() != 0) {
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
		return AIHand;
	}

	public ArrayList<Card> getSplitHand() {
		return splitAIHand;
	}

	// If player didn't split, leave the second parameter a null.
	public void hit(Card card) {
		AIHand.add(card);
		getValueOfHand();

		if (points > 17 && points < 21) {
			stay = true;
			bust1 = false;
		} else if (points == 21) {
			stay = true;
			blackJack();
		} else if (points > 21) {
			balance -= bettingAmount;
			bettingAmount = 0;
			bust1 = true;
		}
	}

	public void splitHit(Card card) {
		if (splitAIHand.size() != 0) {
			splitAIHand.add(card);
		}

		getValueOfSplitAIHand();

		if (splitPoints > 17 && splitPoints < 21) {
			stay = true;
			bust2 = false;
		} else if (splitPoints == 21) {
			stay = true;
			blackJack();
		} else if (splitPoints > 21) {
			balance -= bettingAmount;
			bettingAmount = 0;
			bust2 = true;
		}
	}

	public void blackJack() {
		if (points == 21) {
			balance += (bettingAmount * 2);
			bettingAmount = 0;

			System.out
					.println("Player has won black jack! You get double your bet! " + "New Balance: " + "$" + balance);
		}
	}

	public void splitBlackJack() {
		if (splitPoints == 21) {
			balance += (bettingAmount * 2);
			bettingAmount = 0;
		}
	}

	public void win() {
		if (points == 21) {
			balance += (bettingAmount * 2);
			bettingAmount = 0;
		} else {
			balance += bettingAmount;
			bettingAmount = 0;
		}

		System.out.println("\nPlayer has won!!!!" + " New Balance: $" + balance);
	}

	public void splitWin() {
		if (splitPoints == 21) {
			balance += (bettingAmount * 2);
			bettingAmount = 0;
		} else {
			balance += bettingAmount;
			bettingAmount = 0;
		}
	}

	public void lose() {
		balance -= bettingAmount;
		bettingAmount = 0;
		System.out.println("\nPlayer has lost..." + " New Balance: $" + balance);
	}

	public void splitLose() {
		balance -= bettingAmount;
		bettingAmount = 0;
	}

	public void tie() {
		bettingAmount = 0;
		System.out.println("\nGame ended in tie." + " New Balance: $" + balance);
	}

	public void resetStay() {
		stay = false;
	}

	public void resetBust() {
		bust1 = false;
	}

	public void stay() {
		if (index >= 0 && index < multipleSplitAIHands.size() && multipleSplitAIHands.get(index) != null) {
			points = 0;
			setCurrentHand(index);
			stay = false;
			index++;
		} else {
			stay = true;
		}
	}

	public void setCurrentHand(int index) {
		if (index >= 0 && index < multipleSplitAIHands.size()) {
			AIHand = multipleSplitAIHands.get(index);
			for (int i = 0; i < AIHand.size(); i++) {
				points += AIHand.get(i).getValue();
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
		if (AIHand.size() != 2 || AIHand.get(0).getValue() != AIHand.get(1).getValue()) {
			System.out.println("Cannot split your hand.");
		}

		// Check if the player has reached the maximum number of splits
		if (multipleSplitAIHands.size() >= 16) {
			System.out.println("You have reached the maximum number of splits.");
		}

		// Create a new hand for the split
		ArrayList<Card> newHand = new ArrayList<>(2);
		newHand.add(AIHand.remove(1)); // Remove the second card from the original hand and add it to the new hand

		// Add the new hand to the list of split hands
		multipleSplitAIHands.add(newHand);

		System.out.println("Split hand added. Total split hands: " + multipleSplitAIHands.size());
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
		for (int i = 0; i < AIHand.size(); i++) {
			starter += AIHand.get(i).toString() + " ";
		}

		return starter;
	}

	public String toStringSplit() {
		String starter = "$" + balance + " - ";
		for (int i = 0; i < splitAIHand.size(); i++) {
			starter += splitAIHand.get(i).toString() + " ";
		}

		return starter;
	}

	public ArrayList<ArrayList<Card>> getMultipleHand() {
		return multipleSplitAIHands;
	}

	public int getMultipleHandSize() {
		return multipleSplitAIHands.size();
	}

	public ArrayList<Card> getAIHand() {
		return AIHand;
	}
}
