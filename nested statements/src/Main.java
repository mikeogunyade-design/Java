import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("enter the age:");
        int age = keyboard.nextInt();

        System.out.println("enter the money");
        float money = keyboard.nextFloat();
        keyboard.nextLine();
        System.out.println("enter the name ");
        String name = keyboard.nextLine();

         System.out.println(name + "having age =" + age + " has " + money + "dollars in pocket.");
      }
    }
