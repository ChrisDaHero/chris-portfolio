public class test {

    public static void main (String[] args)
    {
        int[] array1 = {1, 15, 200, 400, 600, 800};
        int[] array2 = {100, 500, 1000, 1001};
        int[] coolarray = mergepairsofsubarrays(array1, array2);
        for (int num:coolarray)
        {
            System.out.print(num + ", ");
        }
    }


    public static int[] mergepairsofsubarrays(int[] array1, int[] array2)
    {
        int[] arrayresult = new int[array1.length + array2.length];
        int i = 0, j = 0, k = 0;
        while (i < array1.length && j < array2.length) {
            if (array1[i] <= array2[j]) {
                arrayresult[k++] = array1[i++];
            } else {
                arrayresult[k++] = array2[j++];
            }
        }
        while (i < array1.length) {
            arrayresult[k++] = array1[i++];
        }
        while (j < array2.length) {
            arrayresult[k++] = array2[j++];
        }

        return arrayresult;
    }
}
