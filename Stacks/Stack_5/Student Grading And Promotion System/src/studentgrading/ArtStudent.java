package studentgrading;

import java.util.List;
import java.util.Scanner;

public class ArtStudent extends Student implements Promotable, PrintableReport {

private double literature;
private double history;
private double geography;

Scanner scanner = new Scanner(System.in);



    public ArtStudent(String name, String studentId) {
        super(name, studentId);
    }

    @Override
    public void inputMarks() {
        System.out.println("Enter Literature Mark: ");
        literature = scanner.nextDouble();
        System.out.println("Enter History Mark: ");
        history = scanner.nextDouble();
        System.out.println("Enter Geography Mark: ");
        geography = scanner.nextDouble();
    }

    @Override
    public double calculateAverage() {
        return (literature + history + geography) / 3;
    }

    @Override
    public void printReport(Student student) {

    }

    @Override
    public void isPromoted(Student student) {

    }
}
