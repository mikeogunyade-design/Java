public class Lecturer extends Employee {
    String subject;
    String qualification;

    public Lecturer(String name, Date dob, Date dateOfAppointment,
                   String qualification, String subject, int salary) {
        this.name = name;                       // inherited from Person
        this.dob = dob;                         // inherited from Person
        this.dateOfAppointment = dateOfAppointment; // inherited from Employee
        this.qualification = qualification;
        this.subject = subject;
        this.salary = salary;                   // inherited from Employee
    }

    @Override
    void getDetails() {
        System.out.println("Name of Teacher: " + this.name);
        System.out.println("Date of Birth: " + this.dob.getDate());
        System.out.println("Date of Appointment: " + this.dateOfAppointment.getDate());
        System.out.println("Subject: " + this.subject);
        System.out.println("Qualifications: " + this.qualification);
        System.out.println("Salary: " + this.getSalary());
    }
}
