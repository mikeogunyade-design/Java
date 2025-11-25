package studentgrading;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService studentService = new StudentService();
        List<Student> students = new ArrayList<>();


        System.out.println("Enter Number Of Students: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n --- Student " + (i + 1) + "---");
            Student student = studentService.createStudent();
            student.inputMarks();
            student.add(students);
        }


        System.out.println("\n== All Results ===");
        for (Student student: students)
            student.printResult();
    }
}
