public class Student extends User implements Notifiable{
    Student(String name, String email) {
        super(name, email);
    }
    @Override
    public void sendNotification(String message) {
        System.out.println("Email to student " + name + ": " + message);
    }
    void getRole(){
        System.out.println(name + " is a student.");
    }
}
