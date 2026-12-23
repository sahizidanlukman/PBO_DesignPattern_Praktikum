interface Notification {
    void send(String msg);
}

class EmailNotification implements Notification {
    public void send(String msg) {
        System.out.println("Email: " + msg);
    }
}

class SmsNotification implements Notification {
    public void send(String msg) {
        System.out.println("SMS: " + msg);
    }
}

abstract class NotificationCreator {
    abstract Notification createNotification();   // factory method

    void send(String msg) {
        createNotification().send(msg);
    }
}

class EmailCreator extends NotificationCreator {
    Notification createNotification() {
        return new EmailNotification();
    }
}

class SmsCreator extends NotificationCreator {
    Notification createNotification() {
        return new SmsNotification();
    }
}

public class Main {
    public static void main(String[] args) {
        NotificationCreator email = new EmailCreator();
        email.send("Pesanan dikirim");

        NotificationCreator sms = new SmsCreator();
        sms.send("Pesanan dikirim");
    }
}