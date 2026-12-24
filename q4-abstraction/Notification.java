// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 4: Abstraction (Abstract Base Class)

public abstract class Notification {
    protected String recipient;

    public Notification(String recipient) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient is required.");
        }
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }

    public abstract String send(String message);

    public String formatHeader() {
        return "[To: " + recipient + "]";
    }
}
