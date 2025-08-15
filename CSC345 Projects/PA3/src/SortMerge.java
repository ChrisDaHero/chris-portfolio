// Author: Chris G. Peña
// PA3 Part 1: SortMerge
public class SortMerge {
    public static void sort(int[] array)
    {
        if (array.length <= 1)
        {
            return;  // simply returns if array is 1 character long
        }

        else
        {
            int[] finalarray = createfinalarray(array);  // will call method to create a "final" merged array
            int finalarraylength = finalarray.length;    // calls length
            System.arraycopy(finalarray, 0, array, 0, finalarraylength); // changes array to be sorted
        }
    }


    private static int[] createfinalarray(int[] array)
    {
        Queue<int[]> intarray = ArrayCreation(array);    // creates queue for an array of ints
        while (intarray.size() > 1)
        {
            int[] splitarray = intarray.dequeue();       // creates first array
            int[] secondsplitarray = intarray.dequeue(); // creates second array
            int[] finalarray = mergepairsofsortedarrays(splitarray, secondsplitarray); // calls method to merge both!
            intarray.enqueue(finalarray);                // enqueues array
        }
        int[] truefinal = intarray.dequeue();            // dequeues the "true" final array
        return truefinal;
    }


    private static int[] mergepairsofsortedarrays(int[] sortedarray1, int[] sortedarray2)
    {
        // following method merges two sorted arrays
        int[] arrayresult = new int[sortedarray1.length + sortedarray2.length];
        int i = 0, j = 0, k = 0;
        while (i < sortedarray1.length && j < sortedarray2.length) {
            if (sortedarray1[i] <= sortedarray2[j]) {
                arrayresult[k++] = sortedarray1[i++];
            } else {
                arrayresult[k++] = sortedarray2[j++];
            }
        }
        while (i < sortedarray1.length) {
            arrayresult[k++] = sortedarray1[i++];
        }
        while (j < sortedarray2.length) {
            arrayresult[k++] = sortedarray2[j++];
        }

        return arrayresult;
    }


    public static Queue<int[]> ArrayCreation(int[] originalarray)
    {

        int arraylength = originalarray.length;
        Queue<int[]> coolarray = new Queue<>();
        int arraystart = 0;

        for (int i = 1; i < arraylength; i++) // loops through array
        {
            if (originalarray[i] < originalarray[i - 1])
            {
                coolarray.enqueue(integerarray(originalarray, arraystart, i)); // calls method to sort subarray
                arraystart = i;
            }
        }
        coolarray.enqueue(integerarray(originalarray, arraystart, arraylength)); // enqueus subarray
        return coolarray;
    }


    private static int[] integerarray(int[] array, int start, int end)
    {
        int [] newarray = new int[end - start]; // creates new array from current array

        if (end - start >= 0) System.arraycopy(array, start, newarray, 0, end - start);

        return newarray;
    }
}

