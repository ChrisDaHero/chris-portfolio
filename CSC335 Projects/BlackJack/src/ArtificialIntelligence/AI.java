package ArtificialIntelligence;

import model.Card;
import java.util.ArrayList;

public interface AI {
	public void setBet();

	public void getValueOfHand();

	public void clearCards();

	public ArrayList<Card> getAIHand();

	public void hit(Card card);

	public void blackJack();

	public void win();

	public void lose();

	public void tie();

	public void resetStay();

	public void resetBust();

	public Boolean getStatus();

	public Boolean getBust();

	public double getBettingAmount();

	public double getBalance();

	public int getPoints();

	public String toString();

	public void deposit();

	public void withdraw();

	public void setCards(Card card, Card card2);

}
