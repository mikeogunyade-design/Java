public class Main {
    public static void main(String[] args) {
        Date dobOfStudent = new Date(1, 1, 2005); //dob of student
        Date dobOfLecturer = new Date(10, 10, 1995); //dob of teacher
        Date dobOfAppointment = new Date(1, 4, 2024); //dateOfAppointment of teacher


        Lecturer lecturer = new Lecturer("Madhavan", dobOfLecturer, dobOfAppointment, "MTech", "Electronics", 5000);

        Student student = new Student("Belinda", dobOfStudent, lecturer, "Electronics");


        System.out.println();
        lecturer.getDetails();
        student.getDetails();
    }
}
