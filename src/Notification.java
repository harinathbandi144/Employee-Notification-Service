abstract class Notification {

    private int notificationId;
    private String message;
    private Employee employee;

    public Notification(int notificationId, String message, Employee employee) {
        this.notificationId = notificationId;
        this.message = message;
        this.employee = employee;
    }

    abstract String send();

    public Employee getEmployee(){
        return employee;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String displayNotification(){
        return "Notification Id : "+notificationId+
                "\nEmployee Name : "+employee.getEmpName()+
                "\nMessage : "+message+
                "\n";
    }
}
