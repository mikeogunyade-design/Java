package studentgrading;

import java.util.List;
import java.util.Scanner;

public class ScienceStudent extends Student implements Promotable,PrintableReport{

    private double physics;
    private double chemistry;
    private double biology;

    Scanner scanner = new Scanner(System.in);

    public ScienceStudent(String name, String studentId) {
        super(name, studentId);
    }

    @Override
    public void inputMarks() {
        System.out.println("Enter Physics Mark: ");
        physics = scanner.nextDouble();
        System.out.println("Enter Chemistry Mark: ");
        chemistry = scanner.nextDouble();
        System.out.println("Enter Biology Mark: ");
        biology = scanner.nextDouble();
    }

    @Override
    public double calculateAverage() {
        return (physics + chemistry + biology) / 3;
    }

    @Override
    public void printReport(Student student) {

    }

    @Override
    public void isPromoted(Student student) {

    }
}

