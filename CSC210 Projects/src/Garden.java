import java.util.HashMap;

public class Garden {
    Plant[][] array;
    static HashMap<String, String> genreOfPlant = new HashMap<>(); // this is the hashmap of all "types" of plants

    /**
     * This method Garden creates an array along with including all the possible types of flowers with their specific
     * type of plant (those being vegetables, flowers, trees) which can be used to find what each type of plant each
     * plant is!
     *
     * @param IntofRow This parameter is the specific amount of rows that are specified to create the array in which
     *                 the plants will fall under
     * @param IntofCol This parameter is the specific amount of columns that are specified to create the array in which
     *                 the plants will fall under
     */
    public Garden(int IntofRow, int IntofCol) {
        array = new Plant[IntofRow][IntofCol];
        genreOfPlant.put("iris", "flower");
        genreOfPlant.put("lily", "flower");
        genreOfPlant.put("rose", "flower");
        genreOfPlant.put("daisy", "flower");
        genreOfPlant.put("tulip", "flower");
        genreOfPlant.put("sunflower", "flower");
        genreOfPlant.put("oak", "tree");
        genreOfPlant.put("willow", "tree");
        genreOfPlant.put("banana", "tree");
        genreOfPlant.put("coconut", "tree");
        genreOfPlant.put("pine", "tree");
        genreOfPlant.put("garlic", "vegetable");
        genreOfPlant.put("zucchini", "vegetable");
        genreOfPlant.put("tomato", "vegetable");
        genreOfPlant.put("yam", "vegetable");
        genreOfPlant.put("lettuce", "vegetable");
    }

    /**
     * This method as its name shows will plant the specific typeofplant within a garden inside a specific coordinate
     * which is a string which will be converted into an integer that can make sure to be planted within a garden. To
     * make sure the correct symbol is planted the hashmap searches for the specific plant and makes sure to place the
     * correct symbol
     * @param coordinate This parameter is the specific coordinate string which will be turned into two ints of specific
     *                   placements as to where the plant will be planted in the garden.
     * @param typeofplant This parameter is the string of the type of plant in which its symbol will be used to plant
     *                    inside the garden.
     */
    public void willPlant(String coordinate, String typeofplant) {
        String newstring = coordinate.replace("(", ",");
        String newerstring = newstring.replace(")", ",");
        String[] splitstring = newerstring.split(",");
        int rowcoordinate = Integer.parseInt(splitstring[1]);
        int colcoordinate = Integer.parseInt(splitstring[2]);
        String[] splitplant = typeofplant.split("");
        if (genreOfPlant.get(typeofplant.toLowerCase()).equals("flower")) {
            array[rowcoordinate][colcoordinate] = new Flower(typeofplant.toLowerCase(), splitplant[0]);

        }
        if (genreOfPlant.get(typeofplant.toLowerCase()).equals("vegetable")) {
            array[rowcoordinate][colcoordinate] = new Vegetable(typeofplant.toLowerCase(), splitplant[0]);

        }
        if (genreOfPlant.get(typeofplant.toLowerCase()).equals("tree")) {
            array[rowcoordinate][colcoordinate] = new Tree(typeofplant.toLowerCase(), splitplant[0]);
        }
    }

    /**
     * The willPrint method makes sure to utilize the initializerows method to print out the garden row by row
     */
    void willPrint() {
        System.out.println("> PRINT");
        for (int increment = 0; increment < this.array.length; increment++) {
            initializearray(increment);
        }
        System.out.println();
    }

    /**
     * This method will make sure to loop through the garden and row by row print out the garden.
     * @param increment This parameter is the specific amount of rows in which this method will print out the garden
     *                that "increment" amount of times.
     */

    void initializearray(int increment) {
        String row1 = "";
        String row2 = "";
        String row3 = "";
        String row4 = "";
        String row5 = "";
        for (int col = 0; col < this.array[increment].length; col++) {
            if (this.array[increment][col] != null) {
                for (int coolcol = 0; coolcol < 5; coolcol++) {
                    row1 = row1 + this.array[increment][col].usefulArray[0][coolcol];
                    row2 = row2 + this.array[increment][col].usefulArray[1][coolcol];
                    row3 = row3 + this.array[increment][col].usefulArray[2][coolcol];
                    row4 = row4 + this.array[increment][col].usefulArray[3][coolcol];
                    row5 = row5 + this.array[increment][col].usefulArray[4][coolcol];
                }
            }
            else {
                row1 = row1 + ".....";
                row2 = row2 + ".....";
                row3 = row3 + ".....";
                row4 = row4 + ".....";
                row5 = row5 + ".....";
            }
        }
        System.out.println(row1);
        System.out.println(row2);
        System.out.println(row3);
        System.out.println(row4);
        System.out.println(row5);
    }

    /**
     * This method will make sure to grow a "timesgrown" amount to the specific plant it wants to grow!
     * @param timesgrown This parameter makes sure to track the amount of times that this should be grown
     */
    void finalGrow(int timesgrown) {
        String stringofint = Integer.toString(timesgrown);
        System.out.println("> GROW" + " " + stringofint + "\n");
        for (int row = 0; row < PA3Main.rows; row++) {
            for (int col = 0; col < PA3Main.cols; col++) {
                if (this.array[row][col] != null)
                    this.array[row][col].growernotshower(timesgrown);
            }
        }
    }

    /**
     * This method will gro based off of a integer of timesgrown and a string which will either be a coordinate
     * or type of plant and use this information to grow on to the garden.
     * @param timesgrown This parameter is the amount of times the specific plant sshould be grown
     * @param checks This paramter is the specific string which is either a plant name or coordinate
     */
    void finalGrow(int timesgrown, String checks) {
        String stringofint = Integer.toString(timesgrown);
        System.out.println("> GROW" + " " + stringofint + " " + checks + "\n");
        String newstring = checks.replace("(", ",");
        String newerstring = newstring.replace(")", ",");
        String[] splitstring = newerstring.split(",");
        if (splitstring.length >= 2) {
            int rowcoordinate = Integer.parseInt(splitstring[1]);
            int colcoordinate = Integer.parseInt(splitstring[2]);
            if (this.array[rowcoordinate][colcoordinate] != null)
                array[rowcoordinate][colcoordinate].growernotshower(timesgrown);
            else
                System.out.println("Can't grow there.\n");
        } else {
            for (int row = 0; row < PA3Main.rows; row++) {
                for (int col = 0; col < PA3Main.cols; col++) {
                    if (this.array[row][col] != null && this.array[row][col].type.equals(splitstring[0]))
                        this.array[row][col].growernotshower(timesgrown);
                    else
                        System.out.println("Can't grow there.\n");
                }
            }
        }
    }

    /**
     * This method makes sure to harvest the vegetables that would be on a garden grid
     */
    void megaharvest(){
        System.out.println("> HARVEST\n");
        for (int row = 0; row < PA3Main.rows; row++){
            for (int col = 0; col < PA3Main.cols; col++){
                if (this.array[row][col] != null && this.array[row][col] instanceof Vegetable)
                    this.array[row][col] = null;
            }
        }
    }

    /**
     * This method makes sure to harvest the vegetables within a garden and will also make sure to factor in a
     * coordinate string or type of plant string and harvest based off of those parameters.
     * @param checks This parameter will either be a coordinate or type of plant which heavily contributes to the
     *               way the method harvest vegetables.
     */
    void megaharvest(String checks){
        System.out.println("> HARVEST" + " " + checks + "\n");
        String newstring = checks.replace("(", ",");
        String newerstring = newstring.replace(")", ",");
        String[] splitstring = newerstring.split(",");
        if (splitstring.length >= 2) {
            int rowcoordinate = Integer.parseInt(splitstring[1]);
            int colcoordinate = Integer.parseInt(splitstring[2]);
            if (this.array[rowcoordinate][colcoordinate] != null &&
                    array[rowcoordinate][colcoordinate] instanceof Vegetable)
                array[rowcoordinate][colcoordinate] = null;
            else
                System.out.println("Can't harvest there.\n");
        } else{
            for (int row = 0; row < PA3Main.rows; row++){
                for (int col = 0; col < PA3Main.rows; row++){
                    if (this.array[row][col] != null && this.array[row][col] instanceof Vegetable)
                        this.array[row][col] = null;
                }
            }
        }
    }

    /**
     * This method makes sure to remove or "cut" all the trees from within the garden!
     */
    void cutman(){
        System.out.println("> CUT\n");
        for (int row = 0; row < PA3Main.rows; row++){
            for (int col = 0; col < PA3Main.cols; col++){
                if (this.array[row][col] != null && this.array[row][col] instanceof Tree)
                    this.array[row][col] = null;
            }
        }
    }

    /**
     * This method makes sure to remove all trees within the garden given the string which is either a coordinate or
     * a specific type of flower which will affect how the trees are cut
     * @param checks This is the string which is either a coordinate or a type of plant which will dictate how the tree
     *               is cut.
     */
    void cutman(String checks){
        System.out.println("> Cut" + " " + checks + "\n");
        String newstring = checks.replace("(", ",");
        String newerstring = newstring.replace(")", ",");
        String[] splitstring = newerstring.split(",");
        if (splitstring.length >= 2) {
            int rowcoordinate = Integer.parseInt(splitstring[1]);
            int colcoordinate = Integer.parseInt(splitstring[2]);
            if (this.array[rowcoordinate][colcoordinate] != null &&
                    array[rowcoordinate][colcoordinate] instanceof Tree)
                array[rowcoordinate][colcoordinate] = null;
            else
                System.out.println("Can't cut there.\n");
        } else{
            for (int row = 0; row < PA3Main.rows; row++){
                for (int col = 0; col < PA3Main.rows; row++){
                    if (this.array[row][col] != null && this.array[row][col] instanceof Tree)
                        this.array[row][col] = null;
                }
            }
        }
    }

    /**
     * This method makes sure to remove all the flowers within a garden
     */
    void pickme(){
        System.out.println("> PICK\n");
        for (int row = 0; row < PA3Main.rows; row++){
            for (int col = 0; col < PA3Main.cols; col++){
                if (this.array[row][col] != null && this.array[row][col] instanceof Flower)
                    this.array[row][col] = null;
            }
        }
    }

    /**
     * This method removes all flowers given the parameter which is either a coordinate or type of flower which
     * dictates how the flowers will be picked
     * @param checks This parameter is the string which is either a coordinate or a type of flower which affects how
     *               the garden is picked
     */
    void pickme(String checks){
        System.out.println("> PICK" + checks + "\n");
        String newstring = checks.replace("(", ",");
        String newerstring = newstring.replace(")", ",");
        String[] splitstring = newerstring.split(",");
        if (splitstring.length >= 2) {
            int rowcoordinate = Integer.parseInt(splitstring[1]);
            int colcoordinate = Integer.parseInt(splitstring[2]);
            if (this.array[rowcoordinate][colcoordinate] != null &&
                    array[rowcoordinate][colcoordinate] instanceof Flower)
                array[rowcoordinate][colcoordinate] = null;
            else
                System.out.println("Can't pick there.\n");
        } else{
            for (int row = 0; row < PA3Main.rows; row++){
                for (int col = 0; col < PA3Main.rows; row++){
                    if (this.array[row][col] != null && this.array[row][col] instanceof Flower)
                        this.array[row][col] = null;
                }
            }
        }
    }
}


