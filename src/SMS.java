public class SMS extends Notification{

    public SMS(int notificationId, String message, Employee employee) {
        super(notificationId, message, employee);
    }

    public String send(){
        return "SMS HAs been sent to : "+getEmployee().getPhone() + "\nMessage : "+getMessage();
    }

}
