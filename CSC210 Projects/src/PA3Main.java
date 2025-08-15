/**
 * Chris Peña 02/09/23
 * Project #3 Garden
 * This project will read a file and based off of the commands will create a garden based off of those
 * specific instructions (i.e Cut, Pick, Harvest, Grow, etc.).
 */


import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;


public class PA3Main {
    public static int rows;
    public static int cols;
    public static void main(String[] args) throws FileNotFoundException {
        File coolfile = new File(args[0]);
        Scanner newscan = new Scanner(coolfile);
        String[] row = newscan.nextLine().split(" ");
        String[] col = newscan.nextLine().split(" ");
        rows = Integer.parseInt(row[1]);
        cols = Integer.parseInt(col[1]);
        Garden coolgarden = new Garden(rows, cols);
        while (newscan.hasNextLine()){
            String[] command = newscan.nextLine().split(" ");
            if (command[0].equalsIgnoreCase("print")){
                coolgarden.willPrint();
            }
            if (command[0].equalsIgnoreCase("plant")){
                coolgarden.willPlant(command[1], command[2]);
            }
            if (command[0].equalsIgnoreCase("grow")){
                if (command.length == 2){
                    coolgarden.finalGrow(Integer.parseInt(command[1]));
                }
                else {
                    coolgarden.finalGrow(Integer.parseInt(command[1]), command[2]);
                }

            }
            if (command[0].equalsIgnoreCase("harvest")){
                if (command.length == 1){
                    coolgarden.megaharvest();
                }
                else {
                    coolgarden.megaharvest(command[1]);
                }
            }
            if (command[0].equalsIgnoreCase("pick")){
                if (command.length == 1){
                    coolgarden.pickme();
                }
                else {
                    coolgarden.pickme(command[1]);
                }
            }
            if (command[0].equalsIgnoreCase("cut")){
                if (command.length == 1){
                    coolgarden.cutman();
                }
                else {
                    coolgarden.cutman(command[1]);
                }
            }
        }
    }
}
