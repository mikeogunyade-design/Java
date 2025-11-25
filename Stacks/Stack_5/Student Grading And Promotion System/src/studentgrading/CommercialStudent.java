package studentgrading;

import java.util.List;
import java.util.Scanner;

public class CommercialStudent extends Student implements Promotable, PrintableReport{

    private double accounting;
    private double commerce;
    private double economics;

    Scanner scanner = new Scanner(System.in);


    public CommercialStudent(String name, String studentId) {
        super(name, studentId);
    }

    @Override
    public void inputMarks() {
        System.out.println("Enter Accounting Mark: ");
        accounting = scanner.nextDouble();
        System.out.println("Enter Commerce Mark: ");
        commerce = scanner.nextDouble();
        System.out.println("Enter Economics Mark: ");
        economics = scanner.nextDouble();
    }

    @Override
    public double calculateAverage() {
        return (accounting + commerce + economics)/ 3;
    }

    @Override
    public void printReport(Student student) {
        
    }

    @Override
    public void isPromoted(Student student) {
    }
}
