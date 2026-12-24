// Name: Alexander Yaw Amofah
// Student ID: 22017281
// Question 2: Inheritance (Campus Device)

public class CampusDevice {
    protected String assetTag;
    protected String ownerName;
    protected boolean active;

    public CampusDevice(String assetTag, String ownerName) {
        if (assetTag == null || assetTag.isBlank()) {
            throw new IllegalArgumentException("Asset tag is required.");
        }
        this.assetTag = assetTag;
        this.ownerName = ownerName;
        this.active = true;
    }

    public String getAssetTag() {
        return assetTag;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getDeviceSummary() {
        return String.format("[%s] %s (%s)", assetTag, ownerName, active ? "Active" : "Inactive");
    }
}
