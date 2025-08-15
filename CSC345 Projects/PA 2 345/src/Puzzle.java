import java.util.HashSet;
import java.util.Set;


public class Puzzle {
    private Grid grid;

    //constructor--may be updated as necessary
    public Puzzle(Grid grid) {
        this.grid = grid;
    }

    //required method to be implemented
    //find "word" in the grid starting at location (r, c)
    //return the path as a String
    public String find(String word, int r, int c) {
        String[] splitstring = word.split("");
        Deque<Loc> breathpath = new Deque<>();
        breathpath.addToFront(grid.getLoc(r, c));

        String firstsearch = breathfirstsearch(splitstring[0], r, c, breathpath);
        if (firstsearch == null) {
            return "Word not here";
        }

        char xchar = firstsearch.charAt(1);
        char ychar = firstsearch.charAt(3);
        String turnxString = Character.toString(xchar);
        String turnyString = Character.toString(ychar);
        int xCoord = Integer.parseInt(turnxString);
        int yCoord = Integer.parseInt(turnyString);

        Deque<Loc> depthpath = new Deque<>();
        depthpath.addToFront(grid.getLoc(xCoord, yCoord));


        boolean coolword = depthfirstsearch(word, 1,
                xCoord, yCoord, depthpath, new HashSet<>());

        if (coolword) {
            return depthpath.toString();
        }

        return "Word not found";
    }

    private String breathfirstsearch(String lettertarget, int coolrow, int coolcolumn, Deque<Loc> newpath) {
        Deque<Loc> breathfirstdeque = new Deque<>();
        String builder = "";
        breathfirstdeque.addToFront(grid.getLoc(coolrow, coolcolumn));   // adds starting to deque

        while (!breathfirstdeque.isEmpty()) {
            Loc checkspot;
            try {
                checkspot = breathfirstdeque.getFirst();
            } catch (EmptyDequeException e) {
                throw new RuntimeException(e);
            }

            if (checkspot.getVal().equals(lettertarget))
            {
                newpath.addToBack(checkspot);
                builder += checkspot;
            }

            int[] xval = {-1, 0, 1, 0};
            int[] yval = {0, 1, 0, -1};

            for (int i = 0; i < 4; i++) {
                int xcheck = checkspot.row + xval[i];
                int ycheck = checkspot.col + yval[i];

                Loc nextcheck = grid.getLoc(xcheck, ycheck);
                if (nextcheck != null && !nextcheck.getVal().equals("X")) {
                    breathfirstdeque.addToBack(nextcheck);
                    newpath.addToBack(nextcheck);
                }
            }
        }
        return builder;
    }


     private boolean depthfirstsearch(String word, int wordcount, int xval, int yval, Deque<Loc> path,
                                      Set<Loc> visited)
    {
        if (wordcount == word.length())
        {
            return true;
        }

        int[] newxval = {-1, 0, 1, 0};
        int[] newyval = {0, 1, 0, -1};

        for (int i = 0; i < 4; i++)
        {
            int currentx = xval + newxval[i];
            int currenty = yval + newyval[i];

            Loc nextcheck = grid.getLoc(currentx, currenty);

            if (nextcheck != null && !visited.contains(nextcheck) && !nextcheck.getVal().equals("X") &&
                    nextcheck.getVal().equals(String.valueOf(word.charAt(wordcount))))
            {
                path.addToBack(nextcheck);
                visited.add(nextcheck);

            }

            if (depthfirstsearch(word, wordcount + 1, currentx, currenty, path, visited)) {
                return true;
            }

            try {
                path.removeLast();
            } catch (EmptyDequeException e) {
                throw new RuntimeException(e);
            }

            visited.remove(nextcheck);
        }
        return false;
    }
}
    
