import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Harry", "harry@gmail.com", 9100900801L));
        employees.add(new Employee(102, "Rahul", "rahul@gmail.com", 9876543210L));
        employees.add(new Employee(103, "Priya", "priya@gmail.com", 9988776655L));
        employees.add(new Employee(104, "Arjun", "arjun@gmail.com", 9123456789L));
        employees.add(new Employee(105, "Sneha", "sneha@gmail.com", 9098765432L));
        employees.add(new Employee(106, "Vikram", "vikram@gmail.com", 9012345678L));
        employees.add(new Employee(107, "Ananya", "ananya@gmail.com", 9345678901L));
        employees.add(new Employee(108, "Karthik", "karthik@gmail.com", 9567890123L));
        employees.add(new Employee(109, "Neha", "neha@gmail.com", 9789012345L));
        employees.add(new Employee(110, "Rohit", "rohit@gmail.com", 8899776655L));

        employees.get(0).setEmail("harry@gmail.com");
        employees.get(0).setPhone(9100900801L);

        Notification email = new Email(101, "your leaves got approved : EMAIL",employees.get(4));
        System.out.println(email.send());

        Notification sms = new SMS(201, "Your Leaves got approved : SMS", employees.get(1));

        NotificationValidation validate = notification -> notification.getEmployee() != null && notification.getMessage() != null;

        NotificationService service = new NotificationService(validate);
        System.out.println(sms.send());

        service.sendNotification(email);

    }
}
