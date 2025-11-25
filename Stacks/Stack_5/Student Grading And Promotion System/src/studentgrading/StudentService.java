package studentgrading;

import studentgrading.ArtStudent;
import studentgrading.CommercialStudent;
import studentgrading.ScienceStudent;
import studentgrading.Student;

import java.util.Scanner;

public class StudentService {
    private Scanner scanner = new Scanner(System.in);

    public Student createStudent(){
        System.out.println("\n Selcet Student type:");
        System.out.println("1. Science: ");
        System.out.println("2. Art:");
        System.out.println("3. Commercial");
        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.println("Enter Student Id: ");
        String studentId = scanner.nextLine();

        switch (choice){
            case 1:
                return new ScienceStudent(name,studentId);
            case 2:
                return new ArtStudent(name, studentId);
            case 3:
                return new CommercialStudent(name, studentId);
            default:
                System.out.println("Invalid choice... Defaulting to Science Student.");
                return new ScienceStudent(name, studentId);
        }

    }

}

