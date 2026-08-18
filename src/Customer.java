public class Customer {
    private String customerId;
    private String name;
    private String licenseNumber;
    private String phone;

    public Customer(String customerId, String name, String licenseNumber, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.phone = phone;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | License: %s | Phone: %s",
                customerId, name, licenseNumber, phone);
    }
}
