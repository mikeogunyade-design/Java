import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1.Add Task");
            System.out.println("2.View Task");
            System.out.println("3.Remove Task");
            System.out.println("4.Exit");

            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("Enter task: ");
                String task = scanner.nextLine();
                tasks.add(task);
            } else if (choice == 2) {
                if (tasks.isEmpty()) {
                    System.out.println("No task is available!");
                } else {
                    System.out.println("Your task");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + "." + tasks.get(i));
                    }
                    System.out.println("------------");
                }
            }else if (choice == 3){
                if (tasks.isEmpty()){
                    System.out.println("No task to remove.");
                }else{
                    System.out.println("Enter the number of task to remove:");
                    int taskNum = scanner.nextInt();
                    scanner.nextLine();
                    if (taskNum >= 1 && taskNum <= tasks.size()) {
                        tasks.remove(taskNum);
                        System.out.println("Task removed successfully!");
                    } else {
                        System.out.println("Invalid task number...");
                    }
                }
            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            }else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}