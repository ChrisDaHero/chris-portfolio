import java.util.Scanner;
public class Battleship {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[][] playerboard = new String[5][5];
        String[][] ocean = new String[5][5];
        String[][] angryrobot = new String[5][5]; // this is the computers board which isn't shown
        newgrid(playerboard);
        newgrid(ocean);
        newgrid(angryrobot);
        System.out.print("What is your first name? ");
        String firstName = input.nextLine();
        System.out.println("Place Your Ships " + firstName + "!");
        System.out.println("You have two cruisers that are both of length 3");
        System.out.println("Place ship number 1:"); // have to do this twice for two separate ships
        inputship(playerboard);
        System.out.println("Place ship number 2:"); // second time!
        inputship(playerboard);
        releaseboard(playerboard);
        enemyai(angryrobot);
        inputattacks(angryrobot, firstName, ocean, playerboard);
    }

    /**
     * The method newgrid will initialize a 5 * 5 grid with "-" representing an empty space
     * onto a 2D list
     */
    public static void newgrid(String[][] coolgrid) {
        for (int row = 0; row < 5; row++)
            for (int column = 0; column < 5; column++)
                coolgrid[row][column] = "-";
    }

    /**
     * The releaseboard method will make sure to print out a 2D grid
     * of an initialized 5 * 5 grid.
     */
    public static void releaseboard(String[][] coolgrid) {
        for (int row = 0; row < coolgrid.length; row++) {
            for (int column = 0; column < coolgrid[row].length; column++)
                System.out.print(coolgrid[row][column]);
            System.out.println();
        }
    }

    /**
     * inputship will take a string input and slice it then will convert the
     * sliced letter into an int then turn the string number into an int then
     * finally will place an "X" onto the grid which will represent the first
     * ship position. This will be looped three times to represent one battleship!
     */
    public static void inputship(String[][] grid) {
        String tutorial = "Enter the row and column (eg. B2)";
        for (int i = 0; i < 3; i++) {
            System.out.println(tutorial);
            Scanner placements = new Scanner(System.in);
            String input = placements.nextLine();
            String slicer = input.substring(0, 1);
            String slicer2 = input.substring(1);
            int row; // will create integer based on row letter i.e A = 0, etc
            if (slicer.equals("A")) {
                row = 0;
            } else if (slicer.equals("B")) {
                row = 1;
            } else if (slicer.equals("C")) {
                row = 2;
            } else if (slicer.equals("D")) {
                row = 3;
            } else {
                row = 4;
            }
            int column = Integer.parseInt(slicer2); // just parses string into Int.
            grid[row][column] = "X";
        }
    }

    /**
     * The method isempty will use the int arguments and will do a boolean check if the locations around the
     * row and column are available and will return either True or False.
     */
    public static boolean isempty(int row, int column, int waypoint, String[][] grid) {
        if (waypoint == 1) {
            return grid[row][column].equals("-") && grid[row][column - 1].equals("-") && grid[row][column + 1].equals("-");
        } else {
            return grid[row][column].equals("-") && grid[row - 1][column].equals("-") && grid[row + 1][column].equals("-");
        }
    }

    /**
     * This method will create random ship locations for the computer player by using a random number
     * generator to dictate if the ship will be horizontal or vertical and two random ints which dictate
     * which row and column it will be placed inside. The while loop will continue to loop until all of
     * one ship is placed.
     */
    public static void enemyai(String[][] grid) {
        int shipsremaining = 2;
        while (shipsremaining != 0) {
            int verticalorhorizontal = (int) (Math.random() * 2);
            int randomrow = (int) ((Math.random() * 3) + 1);
            int crazycolumn = (int) ((Math.random() * 3) + 1);

            // The random vertical or horizontal check makes sure that the ship that is created maintains its shape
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

    /**
     * This method will randomize attacks while making sure it is not attacking previously attacked spots
     * and will ultimately place an "M" on the argument grid if it missed or a "H" if it hit. To assist
     * the input attacks method it also returns an integer which will be used to subtract the amount of
     * spots left to hit if triggered.
     */
    public static int enemyhit(String[][] grid){
        int randomrow = (int) (Math.random() * 5);
        int crazycolumn = (int) (Math.random() * 5);
        // while loop makes sure to create valid attacks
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

    /**
     * This method is respsonsible for tracking the attacks you will deal to the computers ships
     * and how many spots you have hit and how many spots you have remaining to be hit from the
     * enemy. This method will take input and will check if the called shot exists for the enemy
     * and place an "H" or "M" on an ocean grid for the player to track their progress. If you
     * succesfully sink the enemy you win but if the enemy sinks you lose!
     */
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
            int row;
            if (slicedattack.equals("A")) {
                row = 0;
            } else if (slicedattack.equals("B")) {
                row = 1;
            } else if (slicedattack.equals("C")) {
                row = 2;
            } else if (slicedattack.equals("D")) {
                row = 3;
            } else {
                row = 4;
            }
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
}