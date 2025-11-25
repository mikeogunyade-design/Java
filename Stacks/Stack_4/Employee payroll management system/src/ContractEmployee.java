public class ContractEmployee extends Employee implements Payable{
    public ContractEmployee(String name, int salary, int i, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        double tax = calculateTax(baseSalary);
        return baseSalary - tax;
    }

    @Override
    protected double calculateTax(double amount) {
        return 0;
    }

    @Override
    public void generatePayslip() {

    }
}
