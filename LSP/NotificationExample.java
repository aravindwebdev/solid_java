class NotificationExample{
    public static void main(String args[]){
        Notification emailNotification = new EmailNotification();
        Notification smsNotification = new SMSNotification();
        emailNotification.send();
        smsNotification.send();
    }
}

class Notification{
    public void send(){
        System.out.println("Sending notification");
    }
}

class EmailNotification extends Notification{
    public void send(){
        System.out.println("Sending email notification");
    }
}

class SMSNotification extends Notification{
    public void send(){
        System.out.println("Sending SMS notification");
    }
}