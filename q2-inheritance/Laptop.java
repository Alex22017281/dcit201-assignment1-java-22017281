// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 2: Inheritance (Laptop Subclass)

public class Laptop extends CampusDevice {
    private String brand;
    private int ramGb;

    public Laptop(String assetTag, String ownerName, String brand, int ramGb) {
        super(assetTag, ownerName);
        this.brand = brand;
        this.ramGb = ramGb;
    }

    public String getBrand() {
        return brand;
    }

    public int getRamGb() {
        return ramGb;
    }

    @Override
    public String getDeviceSummary() {
        return String.format("%s - Laptop: %s (%dGB RAM)", super.getDeviceSummary(), brand, ramGb);
    }
}
