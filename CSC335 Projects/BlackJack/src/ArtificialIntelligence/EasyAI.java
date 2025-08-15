package ArtificialIntelligence;

import model.Card;
import model.Rank;

import java.util.ArrayList;

/*
 * Easy AI is going to really only be able to use hit and stay, 
 * and do basic items, won't be able to be in a more complex system.
 */
public class EasyAI implements AI {
	// All values and elements for the AI
	private double balance;
	private int points;
	private Boolean stay;
	public Boolean bust;
	private double bettingAmount;
	private ArrayList<Card> AIHand = new ArrayList<Card>(2);

	public EasyAI(Card card1, Card card2) {
		balance = 10000;
		AIHand.add(card1);
		AIHand.add(card2);
		getValueOfHand();

		if (points > 17 && points <= 21) {
			stay = true;
			bust = false;
		} else if (points > 21) {
			stay = false;
			bust = true;
		} else {
			stay = false;
			bust = false;
		}

		setBet();
	}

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

	public void clearCards() {
		stay = false;
		AIHand.clear();
		AIHand = new ArrayList<Card>(2);
	}

	public void setBet() {
		if (points < 10) {
			bettingAmount = 3500;
		} else {
			bettingAmount = 1500;
		}
	}

	public ArrayList<Card> getAIHand() {
		return AIHand;
	}

	public void hit(Card card) {
		AIHand.add(card);
		getValueOfHand();

		if (points > 17 && points < 21) {
			stay = true;
			bust = false;
		} else if (points == 21) {
			stay = true;
			blackJack();
		} else if (points > 21) {
			balance -= bettingAmount;
			bettingAmount = 0;
			bust = true;
		}
	}

	public void blackJack() {
		if (points == 21) {
			balance += (bettingAmount * 2);
			bettingAmount = 0;

			System.out.println("AI has won black jack! You get double your bet! " + "New Balance: " + "$" + balance);
		}
	}

	public void win() {
		if (points == 21) {
			blackJack();
		} else {
			balance += bettingAmount;
			bettingAmount = 0;
		}
		System.out.println("\nAI has won!!!!" + " New Balance: $" + balance);
	}

	public void lose() {
		balance -= bettingAmount;
		bettingAmount = 0;
		System.out.println("\nAI has lost..." + " New Balance: $" + balance);
	}

	public void tie() {
		bettingAmount = 0;
		System.out.println("\nGame ended in tie." + " New Balance: $" + balance);
	}

	public void resetStay() {
		stay = false;
	}

	public void resetBust() {
		bust = false;
	}

	public Boolean getStatus() {
		if (stay || bust) {
			return true;
		}
		return false;
	}

	public Boolean getBust() {
		return bust;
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

	public String toString() {
		String starter = "$" + balance + " - ";
		for (int i = 0; i < AIHand.size(); i++) {
			starter += AIHand.get(i).toString() + " ";
		}
		return starter;
	}

	public void deposit() {
		balance += bettingAmount;
	}

	public void withdraw() {
		balance -= bettingAmount;
	}

	public void setCards(Card card1, Card card2) {
		AIHand.set(0, card1);
		AIHand.set(1, card2);

		AIHand.subList(2, AIHand.size()).clear();
	}
}
