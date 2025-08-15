package Testing;
import ArtificialIntelligence.AI;
import ArtificialIntelligence.EasyAI;
import ArtificialIntelligence.HardAI;
import model.Card;
import model.Rank;
import model.Suit;

public class ThrowawayTesting {
	public static void main(String[] args)
	{
		easyAITests();
		
	}
	
	
	
	public static void easyAITests()
	{
		// this tests getPoints
		Card card1 = new Card(Rank.TEN, Suit.DIAMONDS);
		Card card2 = new Card(Rank.TEN, Suit.HEARTS);
		Card card3 = new Card(Rank.DEUCE, Suit.CLUBS);
		EasyAI dumbAI = new EasyAI(card1, card2);
		System.out.println(dumbAI.getPoints());
		System.out.println(dumbAI.getBalance());
		
		// shows the hand
		System.out.println(dumbAI.getAIHand().toString());
		
		dumbAI.hit(card2);
		System.out.println(dumbAI.getAIHand().toString());
		System.out.println(dumbAI.getPoints());
		
		System.out.println(dumbAI.getBalance());
		dumbAI.clearCards();
		System.out.println(dumbAI.getAIHand());
		
		dumbAI.hit(card3);
		dumbAI.hit(card2);
		System.out.println(dumbAI.getAIHand().toString());
	}

}
