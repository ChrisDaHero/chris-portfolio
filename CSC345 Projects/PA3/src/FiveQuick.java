// Author: Chris G. Peña
// PA3 Part 2: FiveQuick
public class FiveQuick {
    public static void sort(int[] array)
    {
        if (array.length <= 1)
        {
            return;
        }
        quicksort(array, 0, array.length - 1);
    }

    public static void quicksort(int[] array, int lowgap, int highgap)
    {
        if (lowgap < highgap)  // checks to make sure the lower pivot is still less than the higher one
        {
            if (array[lowgap] > array[highgap])  // checks if lower index is greater than higher index
            {
                finalswap(array, lowgap, highgap); // if so swap
            }

            // following block will create the three pivots and the lower array value and higher array value
            int pivot1 = lowgap + 1;
            int lowvalue = array[lowgap];
            int pivot2 = lowgap + 1;
            int highvalue = array[highgap];
            int pivot3 = highgap - 1;


            while (pivot2 <= pivot3)
            {
                if (array[pivot2] < lowvalue)
                {
                    finalswap(array, pivot2, pivot1); // swap pivot
                    pivot1 += 1;
                    pivot2 += 1;
                }
                else if (array[pivot2] > highvalue)
                {
                    finalswap(array, pivot2, pivot3); // swap pivot
                    pivot3--;
                }
                else
                {
                    pivot2++;
                }
            }

            performallswapsandsorts(array, highgap, lowgap, pivot1, pivot3); // calls method to recurse through!
        }
    }

    private static void performallswapsandsorts(int[] array, int highgap, int lowgap, int pivot1,
                                                int pivot3)
    {
        finalswap(array, lowgap, pivot1 - 1);  // swaps "lowgap" with a reduced pivot
        finalswap(array, highgap, pivot3 + 1); // swaps "highgap" with an increased pivot

        // following block recurses quicksort three times!
        quicksort(array, lowgap, pivot1 - 2);
        quicksort(array, pivot1, pivot3);
        quicksort(array, pivot3 + 2, highgap);
    }


    private static void finalswap(int[] array, int swap1, int swap2) // useful swap method
    {
        int newswap = array[swap1];
        array[swap1] = array[swap2];
        array[swap2] = newswap;
    }


}
