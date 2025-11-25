import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        Scanner keyboard = new Scanner(System.in);

        int cleaningOption ;
        boolean runLoop = true;

        while (runLoop){
        System.out.println("\n\n*************** Sidekick Menu ************");
        System.out.println("1. Clean attic");
        System.out.println("2.Clean living room");
        System.out.println("3.Clean bedroom");
        System.out.println("4.Terminate cleaning");
        System.out.println("Enter choice (1-4); ");

        cleaningOption = keyboard.nextInt();

        switch(cleaningOption) {
            case 1:
                System.out.println("Cleaned attic");
                break;
            case 2:
                System.out.println("Cleaned living room");
                break;
            case 3:
                System.out.println("Cleaned bedroom");
                break;
            case 4:
                runLoop = false;
                break;
            default:
                System.out.println("Sorry, no such option. Try again.");
            }
        }
        System.out.println("Cleaning completed....");
    }
}