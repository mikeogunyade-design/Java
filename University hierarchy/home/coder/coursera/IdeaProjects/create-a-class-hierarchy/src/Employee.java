abstract class Employee extends Person{
    Date dateOfAppointment;
    int salary;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
