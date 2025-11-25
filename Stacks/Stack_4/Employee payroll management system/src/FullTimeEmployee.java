public class FullTimeEmployee extends Employee implements Payable{
    private double overtimeHours;
    private double performancerating;

    public FullTimeEmployee(String name, int salary, int i, double baseSalary) {
        super(name, baseSalary);
    }


    @Override
    public double calculateSalary() {
        double overtimePay = calculateOvertime(overtimeHours);
        double bonus = calculatebonus(performancerating);
        double grossSalary = baseSalary + overtimePay + bonus;
        double tax = calculateTax(grossSalary);
        return grossSalary - tax;
    }

    @Override
    protected double calculateTax(double amount) {
        return 0;
    }

    @Override
    public void generatePayslip() {

    }
}
