import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Times table Generator");

        System.out.println("Enter the number you want to generate the table");
        int number = input.nextInt();

        System.out.println("\n Times table for " + number + ":");
        System.out.println("--------------");

        for (int i = 1; i <= 124; i++) {
            System.out.println(number + "x" + i + "=" + (number * i) );
        }
        input.close();
    }
}
