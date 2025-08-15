import java.util.Random;
public class DragonBallFighterzRandomTeamBuilder {
    public static void main(String[] args)
    {
        Random randomInt = new Random();
        int assistBound = 3;
        int characterBound = 44;
        int firstCharacter = randomInt.nextInt(characterBound);
        int secondCharacter = randomInt.nextInt(characterBound);
        int thirdCharacter = randomInt.nextInt(characterBound);
        int firstAssist = randomInt.nextInt(assistBound);
        int secondAssist = randomInt.nextInt(assistBound);
        int thirdAssist = randomInt.nextInt(assistBound);

        System.out.print("Your team will be: ");
        characterSelect(firstCharacter);

        System.out.print(" with ");
        assistSelect(firstAssist);

        System.out.print(" and ");

        characterSelect(secondCharacter);
        System.out.print(" with ");
        assistSelect(secondAssist);

        System.out.print(" and ");

        characterSelect(thirdCharacter);
        System.out.print(" with ");
        assistSelect(thirdAssist);

        System.out.println(" ");
        System.out.println("Have Fun!!!");
    }

    public static void characterSelect(int randomNum)
    {
        String[] dragonBallFighterz = {"Android 16", "Android 18", "Majin Android 21",
                "Beerus", "Captain Ginyu", "Frieza", "Cell","Teen Gohan", "Adult Gohan", "SSJ Goku", "SSGSS Goku",
                "Goku Black", "Gotenks", "Hit", "Kid Buu", "Krillin", "Majin Buu", "Nappa", "Piccolo", "Tien", "Trunks",
                "SSJ Vegeta", "SSGSS Vegeta", "Yamcha", "Android 17", "Bardock", "Broly", "Cooler", "Base Goku",
                "Base Vegeta", "Vegito", "Zamasu", "Super Broly", "SSGSS Gogeta", "GT Goku", "Janemba", "Jiren", "Videl"
                ,"SS4 Gogeta", "UI Goku", "Kefla", "Master Roshi", "Super Baby 2", "Lab Coat Android 21"};

        System.out.print(dragonBallFighterz[randomNum]);
    }

    public static void assistSelect(int assistRand)
    {
        String[] assists = {"A assist", "B assist", "C assist"};
        System.out.print(assists[assistRand]);
    }
}
