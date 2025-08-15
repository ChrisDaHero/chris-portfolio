public class Flower extends Plant{
    /**
     * This method makes sure to plant the flower in the specific spot which a flower is required to be placed
     * @param plant This parameter makes sure to dictate the type of plant it is
     * @param identity This parameter is the identity of the string plant
     */
    public Flower(String plant, String identity){
        super(plant, identity);
        this.usefulArray[2][2] = this.identity;
        this.type = "flower";
    }

    /**
     * The following method will make sure to create the bloom of the flower!
     */
    void applyChanges(){

        if (this.timesgrown >= 4){
            this.usefulArray[0][0] = this.identity;
            this.usefulArray[0][4] = this.identity;
            this.usefulArray[4][0] = this.identity;
            this.usefulArray[4][4] = this.identity;
        }

        if (this.timesgrown >= 3){
            this.usefulArray[0][1] = this.identity;
            this.usefulArray[0][3] = this.identity;
            this.usefulArray[1][0] = this.identity;
            this.usefulArray[1][4] = this.identity;
            this.usefulArray[3][0] = this.identity;
            this.usefulArray[3][4] = this.identity;
            this.usefulArray[4][1] = this.identity;
            this.usefulArray[4][3] = this.identity;
        }

        if (this.timesgrown >= 2){
            this.usefulArray[0][2] = this.identity;
            this.usefulArray[1][1] = this.identity;
            this.usefulArray[1][3] = this.identity;
            this.usefulArray[2][0] = this.identity;
            this.usefulArray[2][4] = this.identity;
            this.usefulArray[3][1] = this.identity;
            this.usefulArray[3][3] = this.identity;
            this.usefulArray[4][2] = this.identity;
        }

        if (this.timesgrown >= 1){
            this.usefulArray[2][1] = this.identity;
            this.usefulArray[1][2] = this.identity;
            this.usefulArray[2][3] = this.identity;
            this.usefulArray[3][2] = this.identity;
        }


    }
}
