// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 4: Abstraction (Email Notification Subclass)

public class EmailNotification extends Notification {
    private String subject;

    public EmailNotification(String recipient, String subject) {
        super(recipient);
        this.subject = subject;
    }

    @Override
    public String send(String message) {
        if (message == null || message.isBlank()) {
            return formatHeader() + " Cannot send an empty email.";
        }
        return String.format("%s Email sent | Subject: %s | Body: %s", formatHeader(), subject, message);
    }
}
