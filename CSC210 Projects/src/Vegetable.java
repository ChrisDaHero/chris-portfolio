public class Vegetable extends Plant {

    /**
     * This method will make sure to plant a flower in its required location with its required identity
     * @param plant This is the name of the plant in whose string identity will be placed in the garden
     * @param identity This is the string identity of the plant which will be placed in the garden
     */
    public Vegetable(String plant, String identity){
        super(plant, identity);
        this.usefulArray[0][2] = this.identity;
        this.type = "vegetable";
    }

    /**
     * This is the method that will make sure to apply the gardens changes
     */
    void applyChanges(){
        for (int row = 0; row <= timesgrown; row++){
            this.usefulArray[row][2] = this.identity;
        }
    }
}
