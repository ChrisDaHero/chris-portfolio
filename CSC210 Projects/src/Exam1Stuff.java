import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Exam1Stuff
{
    private static final int NROWS = 9;
    private static final int NCOLS = 9;

    public static void main (String[] args)
    {
        int [] list = {4, 5, 1, 2, 9, -3};
        System.out.println((linearsearch(list, 2)));


        Map<Character, Integer> ccMap = new TreeMap<>();

        char[] strArray = args[0].toCharArray();

        for (char c: strArray)
            if (ccMap.containsKey(c))
                ccMap.put(c, ccMap.get(c) + 1);
            else
                ccMap.put(c, 1);

        for (Character key: ccMap.keySet())
            System.out.println(key + " " + ccMap.get(key));
    }

    public static int linearsearch(int[] newlist, int number){
        for (int i = 0; i < newlist.length; i++)  // classic for loop to find where in a list a number is!
            if (number == newlist[i])
                return i;
        return -1;
    }

    public static int[][] readASolution()
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a sudoku puzzle");
        int[][] grid = new int[NROWS][NCOLS];
        for (int r = 0; r < NROWS; r++)
            for (int c = 0; c < NCOLS; c++)
                grid[r][c] = input.nextInt();
        return grid;
    }
}
