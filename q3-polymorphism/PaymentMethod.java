// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 3: Polymorphism (Base Payment Class)

public class PaymentMethod {
    protected String accountHolder;

    public PaymentMethod(String accountHolder) {
        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder is required.");
        }
        this.accountHolder = accountHolder;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String pay(double amount) {
        if (amount <= 0) {
            return "Invalid payment amount.";
        }
        return String.format("Paid GHS %.2f via generic payment for %s", amount, accountHolder);
    }
}
