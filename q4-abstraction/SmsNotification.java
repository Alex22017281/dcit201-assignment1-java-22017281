// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 4: Abstraction (SMS Notification Subclass)

public class SmsNotification extends Notification {
    private String senderId;

    public SmsNotification(String recipient, String senderId) {
        super(recipient);
        this.senderId = senderId;
    }

    @Override
    public String send(String message) {
        if (message == null || message.isBlank()) {
            return formatHeader() + " Cannot send an empty SMS.";
        }
        return String.format("%s SMS sent from %s: %s", formatHeader(), senderId, message);
    }
}
