import java.util.Scanner;

public class Figuringoutbattleshipstuff {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[][] playerboard = new String[5][5];
        String[][] ocean = new String[5][5];
        String[][] angryrobot = new String[5][5];
        newgrid(playerboard);
        newgrid(ocean);
        newgrid(angryrobot);
        System.out.print("What is your first name? ");
        String firstName = input.nextLine();
        System.out.println("Place Your Ships " + firstName + "!");
        System.out.println("You have two cruisers that are both of length 3");
        System.out.println("Place ship number 1:");
        inputship(playerboard);
        System.out.println("Place ship number 2:");
        inputship(playerboard);
        releaseboard(playerboard);
        enemyai(angryrobot);
        inputattacks(angryrobot, firstName, ocean, playerboard);



    }

    public static void newgrid(String[][] coolgrid) {
        for (int row = 0; row < 5; row++)
            for (int column = 0; column < 5; column++)
                coolgrid[row][column] = "-";
    }

    public static void releaseboard(String[][] coolgrid) {
        for (String[] strings : coolgrid) {
            for (String string : strings) System.out.print(string);
            System.out.println();
        }

    }

    public static void inputship(String[][] grid) {
        String tutorial = "Enter the row and column (eg. B2)";
        for (int i = 0; i < 3; i++) {
            System.out.println(tutorial);
            Scanner placements = new Scanner(System.in);
            String input = placements.nextLine();
            String slicer = input.substring(0, 1);
            String slicer2 = input.substring(1);
            int row = switch (slicer) {
                case "A" -> 0;
                case "B" -> 1;
                case "C" -> 2;
                case "D" -> 3;
                default -> 4;
            };
            int column = Integer.parseInt(slicer2);
            grid[row][column] = "X";


        }

    }

    public static void enemyai(String[][] grid) {
        int shipsremaining = 2;
        while (shipsremaining != 0) {
            int verticalorhorizontal = (int) (Math.random() * 2);
            int randomrow = (int) ((Math.random() * 3) + 1);
            int crazycolumn = (int) ((Math.random() * 3) + 1);

            if (verticalorhorizontal == 1 && isempty(randomrow, crazycolumn, verticalorhorizontal, grid)) {
                grid[randomrow][crazycolumn] = "X";
                grid[randomrow][crazycolumn - 1] = "X";
                grid[randomrow][crazycolumn + 1] = "X";
                shipsremaining--;

            } else if (verticalorhorizontal == 0 && isempty(randomrow, crazycolumn, verticalorhorizontal, grid)) {
                grid[randomrow][crazycolumn] = "X";
                grid[randomrow - 1][crazycolumn] = "X";
                grid[randomrow + 1][crazycolumn] = "X";
                shipsremaining--;
            }

        }
    }

    public static boolean isempty(int row, int column, int waypoint, String[][] grid) {
        if (waypoint == 1) {
            return grid[row][column].equals("-") && grid[row][column - 1].equals("-") && grid[row][column + 1].equals("-");
        } else {
            return grid[row][column].equals("-") && grid[row - 1][column].equals("-") && grid[row + 1][column].equals("-");
        }

    }

    public static void inputattacks(String[][] grid, String firstname, String[][] ocean, String[][] player) {
        int hitcount = 6;
        int shipsremaining = 6;
        String attacktutorial = "Call your shot" + " " + firstname + "!";
        String moretutorial = "Enter the row and column (eg. B2)";
        while (hitcount > 0 && shipsremaining > 0) {
            System.out.println(attacktutorial);
            System.out.println(moretutorial);
            Scanner majorattack = new Scanner(System.in);
            String attackpoint = majorattack.nextLine();
            String slicedattack = attackpoint.substring(0, 1);
            String slicedattack2 = attackpoint.substring(1);
            int row = switch (slicedattack) {
                case "A" -> 0;
                case "B" -> 1;
                case "C" -> 2;
                case "D" -> 3;
                default -> 4;
            };
            int column = Integer.parseInt(slicedattack2);
            if (grid[row][column].equals("X")) {
                ocean[row][column] = "H";
                hitcount--;

            }
            else{
                ocean[row][column] = "M";
            }
            releaseboard(ocean);
            System.out.println(" ");
            releaseboard(player);
            if (hitcount == 0){
                System.out.println("You win" + " " + firstname + "!!!");
            }
            else {
                System.out.println("Press the enter key to see the computer's shot:");
                Scanner input = new Scanner(System.in);
                String nothing = input.nextLine();
                shipsremaining = shipsremaining - enemyhit(player);
                releaseboard(ocean);
                System.out.println(nothing);
                releaseboard(player);}
            if (shipsremaining == 0){
                System.out.println("You lose" + " " + firstname + "!!!");
            }


        }

    }
    public static int enemyhit(String[][] grid){
        int randomrow = (int) (Math.random() * 5);
        int crazycolumn = (int) (Math.random() * 5);
        while (!grid[randomrow][crazycolumn].equals("-") && !grid[randomrow][crazycolumn].equals("X")){
            randomrow = (int) (Math.random() * 5);
            crazycolumn = (int) (Math.random() * 5);
        }
        if (grid[randomrow][crazycolumn].equals("-")){
            grid[randomrow][crazycolumn] = "M";
            return 0;
        }
        else{
            grid[randomrow][crazycolumn] = "H";
            return 1;
        }
    }
}







