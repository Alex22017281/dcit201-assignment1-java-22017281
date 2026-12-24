// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 3: Polymorphism (Card Payment Subclass)

public class CardPayment extends PaymentMethod {
    private String lastFourDigits;

    public CardPayment(String accountHolder, String lastFourDigits) {
        super(accountHolder);
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public String pay(double amount) {
        if (amount <= 0) {
            return "Invalid card payment amount.";
        }
        return String.format("Paid GHS %.2f via Card (**** %s) for %s", amount, lastFourDigits, accountHolder);
    }
}
