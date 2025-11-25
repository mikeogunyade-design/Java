public class PartTimeEmployee extends Employee implements Payable{
    private double hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int salary, int i, double baseSalary) {
        super(name, baseSalary);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        double gross = hoursWorked * hourlyRate;
        double tax = calculateTax(gross);
        return gross - tax;
    }

    @Override
    protected double calculateTax(double amount) {
        return 0;
    }

    @Override
    public void generatePayslip() {

    }
}
