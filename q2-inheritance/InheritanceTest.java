// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 2: Inheritance (Test Class)

public class InheritanceTest {
    public static void main(String[] args) {
        CampusDevice device = new CampusDevice("UG-001", "Physics Lab");
        Laptop laptop = new Laptop("UG-102", "Alexander Amofah", "Dell XPS", 16);

        System.out.println("Base device: " + device.getDeviceSummary());
        System.out.println("Laptop: " + laptop.getDeviceSummary());

        laptop.setActive(false);
        System.out.println("After deactivating: " + laptop.getDeviceSummary());

        System.out.println("Asset tag: " + laptop.getAssetTag());
        System.out.println("Owner: " + laptop.getOwnerName());
        System.out.println("Brand: " + laptop.getBrand() + ", RAM: " + laptop.getRamGb() + "GB");
    }
}
