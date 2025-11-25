//TODO 10: make the Employee class implement EmployeeInterface
class Employee extends Person implements EmployeeInterface{
    //TODO 11: declare basicPay as int attribute
    double basicPay;
    Employee(String name, int age, int basic) {
        this.name = name;
        this.age=age;
        this.basicPay = basic;
    }
    @Override
    public double computeSalary() {
        double salary;
        //TODO 12: salary calculation logic goes here - basicPay+50 percent of basicPay
        salary = basicPay + (0.5 * basicPay);
        return salary;
    }
    @Override
    public double computeTax() {
        double tax;
        //TODO 13: tax is 10 percent of basicPay
        tax = 0.1 * basicPay;
        return tax;
    }
    @Override
    public void getDetails() {
        super.getDetails();
        //TODO 14: add print statements to print basicPay, salary and tax
        double salary = computeSalary();
        double tax = computeTax();

        System.out.println("Basic Pay: " + basicPay);
        System.out.println("Salary: " + salary);
        System.out.println("Tax: " + tax);
    }
}