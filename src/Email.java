public class Email extends Notification{

    public Email(int notificationId, String message, Employee employee) {
        super(notificationId, message, employee);
    }

    public String send(){
        return "Your Email Sent to : "+getEmployee().getEmpName() + "\nMessage : "+getMessage();
    }
}
