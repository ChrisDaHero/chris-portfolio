import java.util.Scanner;

public class ForLoopPractice {
    public static void table() {
        Scanner numberimput = new Scanner(System.in);
        String thenumba = numberimput.next();
        int intofthenumba = Integer.parseInt(thenumba);
        for (int j = 1; j < 11; j++){
            String stringj = Integer.toString(j);
            int multiple = intofthenumba * j;
            String stringmultiple = Integer.toString(multiple);
            System.out.println(thenumba + "x" + stringj + "=" + stringmultiple);

        }




    }




}
