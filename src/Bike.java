public class Bike extends TwoWheeler {

    public Bike(String vehicleId, String brand, String model, double rentPerHour) {
        super(vehicleId, brand, model, rentPerHour);
    }

    @Override
    public double calculateRent(int hours) {
        // Plain flat rate
        return hours * getRentPerHour();
    }

    @Override
    public String getCategory() {
        return "BIKE";
    }
}
