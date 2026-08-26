public class NotificationService implements NotificationSender{

    private NotificationValidation validation;
    public NotificationService(NotificationValidation validation){
        this.validation = validation;
    }

    public void sendNotification(Notification notification){
        if(validation.validate(notification)){
            //System.out.println(notification.displayNotification());
            System.out.println(notification.send());
        }
    }
}
