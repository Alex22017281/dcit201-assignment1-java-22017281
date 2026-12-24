// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 1: Encapsulation (Mobile Money Wallet Test)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0244123456", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Initial: " + wallet1);
        System.out.println("Deposit 500: " + wallet1.deposit(500.0));
        System.out.println("Negative deposit (-50): " + wallet1.deposit(-50.0));

        System.out.println("Wrong PIN withdraw: " + wallet1.withdraw(100.0, "9999"));
        System.out.println("Over-balance withdraw: " + wallet1.withdraw(900.0, "1234"));
        System.out.println("Valid withdraw 150: " + wallet1.withdraw(150.0, "1234"));

        System.out.println("Daily limit test (6000): " + wallet1.withdraw(6000.0, "1234"));

        System.out.println("Transfer 200 to Kwame: " + wallet1.transfer(wallet2, 200.0, "1234"));
        System.out.println("Wrong PIN change: " + wallet1.changePin("0000", "2468"));
        System.out.println("Valid PIN change: " + wallet1.changePin("1234", "2468"));

        System.out.println("Wallet 1: " + wallet1 + " | Txns: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2: " + wallet2 + " | Txns: " + wallet2.getTransactionCount());

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        try {
            new MoMoWallet("Bad PIN", "0244123456", "12ab");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid PIN: " + e.getMessage());
        }
    }
}
