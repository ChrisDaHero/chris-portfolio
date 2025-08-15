// Author: Chris G. Peña
// PA3 Part 4: LocSort
public class LocSort {    
    public static void selectionSort(int[] a, int d)
    {
        for (int i = 0; i < a.length; i++)
        {
            int currentmin = i;
            for (int j = i + 1; j <= Math.min(i + d, a.length - 1); j++)  // loops through until min is reached
            {
                if (a[j] < a[currentmin])
                {
                    currentmin = j;  // will swap!

                }
            }

            int temporary = a[i];
            a[i] = a[currentmin];    // due to selection sort will "select" a new min!
            a[currentmin] = temporary;
        }

    }

    public static void insertionSort(int[] a, int d)
    {
	for (int i = 1; i < a.length; i++)
    {
        int keyval = a[i];
        int secondarykeyval = i - 1;
        while (secondarykeyval >= 0 && a[secondarykeyval] > keyval && secondarykeyval >= i - d)
        {
            a[secondarykeyval + 1] = a[secondarykeyval]; // inserts the specific value where required
            secondarykeyval--;
        }
        a[secondarykeyval + 1] = keyval;  // creates new keyval to be inserted
    }
    }

    private static void sink(int[] a, int i, int n,int d)  // required sink method for heapsort
    {
        while (i * d + 1 < n)
        {
            int maxChild = i * d + 1;
            for (int j = 1; j < d && i * d + 1 + j < n; j++) {
                if (a[i * d + 1 + j] > a[maxChild]) {
                    maxChild = i * d + 1 + j; // a new maxChild is created
                }
            }
            if (a[i] < a[maxChild]) {        // compares with maxChild
                int temp = a[i];
                a[i] = a[maxChild];
                a[maxChild] = temp;
                i = maxChild;                // i is the new maxChild
            } else {
                break;
            }
        }

    }

    public static void heapSort(int[] a, int d)
    {
        int arraylength = a.length;
        for (int i = arraylength/2; i >= 0; i--)
        {
            sink(a, i, arraylength, d);  // will sink bottom up like heapsort requires!
        }

        for (int i = arraylength - 1; i > 0; i--)
        {
            int temp = a[i];
            a[i] = a[0];
            a[0] = temp;
            sink(a, 0, i, d);
        }

    }
}
