public class Main {
    public static void main(String[] args) {
        Employee fullTime = new FullTimeEmployee("Mike", 27000, 12, 9.2);
        Employee partTime = new PartTimeEmployee("Bola", 280000, 24, 6.9);
        Employee contract = new ContractEmployee("Jev", 340000, 16, 8.5);


        System.out.println("=== Employee Payroll Summary === ");

        System.out.println(fullTime.getName() + "(Full-time): $" + fullTime.calculateSalary());
        System.out.println(partTime.getName() + "(Part-time): $" + fullTime.calculateSalary());
        System.out.println(contract.getName() + "(Contract): $" + fullTime.calculateSalary());


    }
}
