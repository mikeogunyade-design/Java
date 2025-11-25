public class Main {
    public static void main(String[] args) {
        ApplicationController controller = new ApplicationController();

        Switchable fan = new Fan();
        Switchable lights = new Lights();
        Switchable refrigirator = new Refrigirator();

        controller.controlApplication(fan);
        controller.controlApplication(lights);
        controller.controlApplication(refrigirator);

    }
}
