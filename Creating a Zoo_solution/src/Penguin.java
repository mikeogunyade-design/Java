public class Penguin extends Animal implements Walk, Swim{
    int walkSpeed;
    int swimSpeed;

    public boolean isSwimming() {
        boolean isSwimming = false;
        return isSwimming;
    }

    public void setSwimming(boolean swimming) {
        boolean isSwimming = swimming;
    }

    public int getWalkSpeed() {
        return walkSpeed;
    }

    public void setWalkSpeed(int walkSpeed) {
        this.walkSpeed = walkSpeed;
    }

    public int getSwimSpeed() {
        return swimSpeed;
    }

    public void setSwimSpeed(int swimSpeed) {
        this.swimSpeed = swimSpeed;
    }

    public Penguin() {
        super("Penguin");
    }



    /** TODO 9(d) Solution: Override the eatingFood() method and implement the method
     *                      "eatingCompleted()" of the Eat interface like the
     *                      Dolphin class.
     **/

    @Override
    public void eatingFood() {
        System.out.println("Penguin: I am eating delicious fish.");
    }

    @Override
    public void eatingCompleted() {
        System.out.println("Penguin: I have eaten fish.");
    }
    /** TODO 9(d) Solution End **/


    /** TODO 9(e) Solution: Implement both the Walk and the Swim interfaces **/


    @Override
    public void swimming() {
        System.out.println("Penguin: I am swimming at the speed " + swimSpeed + " nautical miles per hour");
    }

    @Override
    public void walking() {
        System.out.println("Penguin: I am walking at the speed " + walkSpeed + " mph");
    }
    /** TODO 9(e) Solution End **/


}
/** TODO 9 Solution End **/