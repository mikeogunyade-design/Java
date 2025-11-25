public class Lights implements Switchable {

    @Override
    public void switchOn() {
        System.out.println("Lights are is now ON.");
    }

    @Override
    public void swithchOff() {
        System.out.println("Lights are now OFF. ");

    }
}
