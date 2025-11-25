public class Main {
    public static void main(String[] args) {
        Notifiable notifiable = new Student("Mike", "mike@student.com");
        Notifiable notifiable2 = new Lecturer("Dr Elvis", "elvis@university.com");
        Notifiable notifiable3 = new Admin("Mr Dan", "dan@university.com");

        NotificationService service = new NotificationService();

        service.notifyUser(notifiable, "Your exam starts tomorrow");
        service.notifyUser(notifiable2, "You have a new class schedule");
        service.notifyUser(notifiable3, "System maintenance scheduled tonight");

    }
}
