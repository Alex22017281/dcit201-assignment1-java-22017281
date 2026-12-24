// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 3: Polymorphism (Mobile Money Subclass)

public class MobileMoneyPayment extends PaymentMethod {
    private String phoneNumber;

    public MobileMoneyPayment(String accountHolder, String phoneNumber) {
        super(accountHolder);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String pay(double amount) {
        if (amount <= 0) {
            return "Invalid Mobile Money payment amount.";
        }
        return String.format("Paid GHS %.2f via Mobile Money (%s) for %s", amount, phoneNumber, accountHolder);
    }
}
