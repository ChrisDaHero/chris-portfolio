// Author: Chris G. Peña
// PA3 Part 3: SortGrid
public class SortGrid {
    public static void sort(Grid g) {
        int gridsize = g.size();

        for (int i = 0; i < gridsize; i++) {  // loops through row
            for (int j = 0; i < gridsize - 1; i++) {  // loops through column
                for (int k = 0; k < gridsize - j - 1; k++) { // loops through specific spots in said columns
                    Loc loc1 = g.getLoc(i, k);               // gets location 1
                    Loc loc2 = g.getLoc(i, k + 1);        // gets location 2
                    if (loc1.getIntVal() > loc2.getIntVal()) {
                        g.swap(i, j, i, j + 1);           // will swap locations if loc 1 > loc 2
                    }
                }
            }
        }

        for (int i = 0; i < gridsize; i++) {               // will loop through row to see if sorted
            for (int j = 0; j < gridsize - i - 1; j++) {
                if (comparerow(g, j, j + 1) > 0) {
                    for (int k = 0; k < gridsize; k++) {
                        g.swap(j, k, j + 1, k);
                    }
                }
            }
        }
    }

    private static int comparerow(Grid g, int rowpart1, int rowpart2) { // compares elements if sorted column wise
        int gridsize2 = g.size();
        for (int i = 0; i < gridsize2; i++) {
            Loc loc1 = g.getLoc(rowpart1, i);
            Loc loc2 = g.getLoc(rowpart2, i);

            int difference = loc1.getIntVal() - loc2.getIntVal(); // subtracts to see if sorted
            if (difference != 0) {
                return difference;
            }
        }

        return 0;  // if sorted
    }

    }






