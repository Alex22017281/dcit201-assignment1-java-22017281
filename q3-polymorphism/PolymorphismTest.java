// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 3: Polymorphism (Test Class)

public class PolymorphismTest {
    public static void main(String[] args) {
        PaymentMethod[] methods = {
            new PaymentMethod("Alexander Amofah"),
            new MobileMoneyPayment("Ama Mensah", "0241234567"),
            new CardPayment("Kwame Boateng", "4821")
        };

        double[] amounts = {120.00, 250.50, 75.00};

        for (int i = 0; i < methods.length; i++) {
            System.out.println(methods[i].pay(amounts[i]));
        }

        // Test invalid amount handling
        System.out.println(methods[1].pay(-50.00));
        System.out.println(methods[2].pay(0));
    }
}
