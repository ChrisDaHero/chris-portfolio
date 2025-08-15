package model;

public class Card implements Comparable<Card> 
{
	private Rank rank;
	private Suit suit;
	
	public Card(Rank rank, Suit suit)
	{
		this.rank = rank;
		this.suit = suit;
	}
	
	public Rank getRank()
	{
		return rank;
	}
	
	public Suit getSuit()
	{
		return suit;
	}
	
	public int getValue()
	{
		return rank.getValue();
	}
	
	
	public String toString()
	{
		String result = "";
		if(rank == rank.JACK)
			result += "J";
		else if(rank == rank.QUEEN)
			result += "Q";
		else if(rank == rank.KING)
			result += "K";
		else if(rank == rank.ACE)
			result += "A";
		else
			result += getValue();
		
		if(suit == suit.CLUBS)
			result += '\u2663';
		else if(suit == suit.DIAMONDS)
			result += '\u2666';
		else if(suit == suit.HEARTS)
			result += '\u2665';
		else
			result += '\u2660';
		return result;
	}

	

	@Override
	public int compareTo(Card o) {
		// TODO Auto-generated method stub
		return 0;
	}

}
