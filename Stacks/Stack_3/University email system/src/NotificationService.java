public class NotificationService {
    void notifyUser(Notifiable user, String message){
        user.sendNotification(message);
    }
}
