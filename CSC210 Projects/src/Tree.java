public class Tree extends Plant {

    /**
     * This is the method which creates the tree based off plant and identities and grows it in the specific place
     * where it's supposed to be placed
     * @param plant This parameter is the string for the specific tree which be planted
     * @param identity This parameter is the string of the specific identity which helps place the identity of the plant
     */
    public Tree(String plant, String identity) {
        super(plant, identity);
        this.type = "tree";
        this.usefulArray[4][2] = this.identity;
    }

    /**
     * This method simply makes sure to apply the changed of the specific edit to the row
     */
    void applyChanges(){
        for (int row = 4; row >= 4 - timesgrown; row--){
            this.usefulArray[row][2] = this.identity;
        }
    }

}
