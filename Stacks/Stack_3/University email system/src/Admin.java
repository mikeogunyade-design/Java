public class Admin extends User implements Notifiable{
    Admin(String name, String email) {
        super(name, email);
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Email to admin " + name + ": " + message);
    }
    void getRole() {
        System.out.println(name + " is an administrator.");
    }
}
