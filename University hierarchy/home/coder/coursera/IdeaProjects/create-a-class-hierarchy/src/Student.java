public class Student extends Person {
    String subject;

    Lecturer lecturer;

    Student(String name, Date date , Lecturer lecturer, String subject) {
        this.name = name;
        this.dob = date;
        this.lecturer = lecturer;
        this.subject = subject;
    }

    @Override
    void getDetails() {
        System.out.println("Name of Student: " + this.name);
        System.out.println("Date of Birth: " + this.dob.getDate());
        System.out.println("Subject: " + this.subject);
        System.out.println("Teacher: " + this.lecturer.name);
    }
}
