abstract class Employee {
    String name;
    double baseSalary;

    public Employee(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }


    public abstract double calculateSalary();
    protected double calculateTax(double amount){
        return amount * 0.1;
    }

    protected double calculateOvertime(double hoursWorked) {

        double hourlyRate = baseSalary / 160;
        return hoursWorked * hourlyRate * 1.5;
    }
    protected double calculatebonus(double performanceRating){
        if (performanceRating >= 9) return baseSalary * 0.20;
        if (performanceRating >= 7) return baseSalary * 0.05;
        return baseSalary * 0.05;
    }
    public String getName(){
        return name;
    }
}

