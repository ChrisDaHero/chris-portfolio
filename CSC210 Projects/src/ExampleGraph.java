import java.util.ArrayList;
import java.util.List;

public class ExampleGraph{
    public static void main(String[] args){
        diceRoll(2);


    }

    public static void diceRoll(int numDice)
    {
        diceRoll(numDice, new ArrayList<Integer>());
    }


    public static void diceRoll(int numDice, List<Integer> rolls)
    {
        if (numDice == 0)
            System.out.println(rolls);
        else
        {
            for (int i = 1; i <= 6; i++)
            {
                rolls.add(i);
                diceRoll(numDice - 1, rolls);
                rolls.remove(rolls.size() - 1);
            }
        }
    }











}