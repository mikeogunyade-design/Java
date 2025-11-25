import java.sql.SQLOutput;

public class Refrigirator implements Switchable {

    @Override
    public void switchOn() {
        System.out.println("Refrigirator is ON.");
    }

    @Override
    public void swithchOff() {
        System.out.println("Refrigirator is OFF. ");
    }
}
