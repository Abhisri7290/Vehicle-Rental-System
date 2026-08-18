
public abstract class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private double rentPerHour;
    private boolean available;

    public Vehicle(String vehicleId, String brand, String model, double rentPerHour) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.rentPerHour = rentPerHour;
        this.available = true;
    }

    public abstract double calculateRent(int hours);

    public abstract String getCategory();

    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getRentPerHour() {
        return rentPerHour;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String displayInfo() {
        return String.format("[%s] %-6s | %-10s %-10s | Rs.%.2f/hr | %s",
                vehicleId, getCategory(), brand, model, rentPerHour,
                available ? "AVAILABLE" : "RENTED OUT");
    }

    @Override
    public String toString() {
        return displayInfo();
    }
}
