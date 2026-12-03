interface Notifier {
    void send(String recipient, String message);

    default void sendUrgent(String recipient, String message) {
        send(recipient, "[URGENT] " + message);
    }

    static String formatMessage(String text) {
        return text == null ? "" : text.trim();
    }
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Email to " + recipient + ": " + Notifier.formatMessage(message));
    }
}

class SmsNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS to " + recipient + ": " + Notifier.formatMessage(message));
    }
}
public class Notification {
    public static void main(String[] args) {
        Notifier email = new EmailNotifier();
        Notifier sms = new SmsNotifier();

        email.send("user@mail.com", "  Order confirmed  ");
        sms.sendUrgent("+919876543210", "OTP is 1234");
    }
}
