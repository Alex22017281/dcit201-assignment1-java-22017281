// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 4: Abstraction (Test Class)

public class AbstractionTest {
    public static void main(String[] args) {
        Notification email = new EmailNotification(
            "alexander.amofah@ug.edu.gh",
            "DCIT 201 Assignment 1"
        );
        Notification sms = new SmsNotification(
            "0241234567",
            "UG-DCIT"
        );

        System.out.println(email.send("Your submission has been received."));
        System.out.println(sms.send("Reminder: Assignment 1 is due tonight."));

        // Test empty message handling
        System.out.println(email.send("   "));
        System.out.println(sms.send(""));
    }
}
