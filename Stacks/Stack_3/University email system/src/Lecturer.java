public class Lecturer extends User implements Notifiable{
    Lecturer(String name, String email) {
        super(name, email);
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Email to lecturer " + name + ": " + message);
    }
    void getRole() {
        System.out.println(name + " is a lecturer.");
    }
}
