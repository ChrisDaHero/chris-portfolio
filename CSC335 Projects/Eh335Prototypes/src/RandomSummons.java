import java.util.Random;
public class RandomSummons {
    public static void main(String[] args)
    {
        Random randomInt = new Random();
        int Summonbound = 4;
        int familiarbound = 5;
        int bigSummon = randomInt.nextInt(Summonbound);
        int familiarSummon = randomInt.nextInt(familiarbound);
        Beastsummon(bigSummon);
        System.out.print(" and ");
        Familiarsummon(familiarSummon);
    }

    public static void Beastsummon(int randomNumber)
    {
        if (randomNumber == 0)
        {
            System.out.print("Summon Wolf");
        }
        else if (randomNumber == 1)
        {
            System.out.print("Summon Boar");
        }
        else if (randomNumber == 2)
        {
            System.out.print("Summon Raven");
        }

        else if (randomNumber == 3)
        {
            System.out.print("Summon Bear");
        }
        else if (randomNumber == 4)
        {
            System.out.print("Summon Spider");
        }

        else
        {
            System.out.print("Error");
        }
    }

    public static void Familiarsummon(int randomNumber)
    {
        if (randomNumber == 0)
        {
            System.out.print("Summon Cat Familiar");
        }
        else if (randomNumber == 1)
        {
            System.out.print("Summon Crab Familiar");
        }
        else if (randomNumber == 2)
        {
            System.out.print("Summon Frog Familiar");
        }

        else if (randomNumber == 3)
        {
            System.out.print("Summon Rat Familiar");
        }
        else if (randomNumber == 4)
        {
            System.out.print("Summon Raven Familiar");
        }

        else if (randomNumber == 5)
        {
            System.out.print("Summon Spider Familiar");
        }

        else
        {
            System.out.print("Error");
        }
    }





}
