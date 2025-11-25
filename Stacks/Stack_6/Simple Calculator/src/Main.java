import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Simple Calculator");
        System.out.println("-------------");

        System.out.println("Enter the first number: ");
        double num_1 = input.nextDouble();

        System.out.println("Enter the second number: ");
        double num_2 = input.nextDouble();

        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Mutiplication");
        System.out.println("4.Division");

        System.out.println("Enter your choice: ");
        int choice = input.nextInt();

        double result;

        switch (choice){
            case 1:
                result = num_1 + num_2;
                System.out.println("Result = " + result);
                break;
            case 2:
                result = num_1 - num_2;
                System.out.println("Result = " + result);
                break;
            case 3:
                result = num_1 * num_2;
                System.out.println("Result = " + result);
                break;
            case 4:
                if (num_2 != 0) {
                    result = num_1 / num_2;
                    System.out.println(result);
                }else {
                    System.out.println("ERROR CANNOT PRINT RESULT. ");
                }
                break;

            default:
                System.out.println("Cannot print choice");
        }
        input.close();
    }
}
