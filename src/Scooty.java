public class Scooty extends TwoWheeler {

    public Scooty(String vehicleId, String brand, String model, double rentPerHour) {
        super(vehicleId, brand, model, rentPerHour);
    }

    @Override
    public double calculateRent(int hours) {
        return hours * getRentPerHour();
    }

    @Override
    public String getCategory() {
        return "SCOOTY";
    }
}
