public abstract class Plant {
    public String type;
    public String plant;
    public String identity;
    public int timesgrown;
    public String[][] usefulArray;

    /**
     * This method is the plant which initializes a type of plant, identity, the times it has grown, and an array!
     * @param plant This parameter is the plant which is initialized
     * @param identity This is the identity that the plant will be using which is a letter
     */
    public Plant(String plant, String identity) {
        this.plant = plant;
        this.identity = identity;
        this.timesgrown = 0;
        this.usefulArray = new String[5][5];
        dotstime();
    }

    /**
     * This method makes sure to place the dots with the array creating a garden
     */
    void dotstime() {
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                this.usefulArray[row][col] = ".";
            }
        }
    }

    /**
     * This method makes sure to grow a certain amount of times within a garden
     * @param timesgrown This parameter is the amount of times in which the plant should be grown
     */
    public void growernotshower(int timesgrown) {
        for (int increment = 0; increment < timesgrown; increment++) {
            if (this.timesgrown < 4) {
                this.timesgrown++;
            }
        }
        applyChanges();
    }

    abstract void applyChanges();
}




