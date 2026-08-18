// Implements a SECOND interface on top of the inherited abstract class,
// showing a class can extend one class but implement multiple interfaces
public class ElectricScooty extends TwoWheeler implements Chargeable {

    private int batteryPercentage;

    public ElectricScooty(String vehicleId, String brand, String model, double rentPerHour) {
        super(vehicleId, brand, model, rentPerHour);
        this.batteryPercentage = 100;
    }

    @Override
    public double calculateRent(int hours) {
        double rent = hours * getRentPerHour();
        // Small convenience surcharge if battery is low when picked up
        if (batteryPercentage < 20) {
            rent += 20;
        }
        return rent;
    }

    @Override
    public String getCategory() {
        return "E-SCOOTY";
    }

    @Override
    public void rent(Customer customer) throws VehicleNotAvailableException {
        super.rent(customer);
        batteryPercentage -= 15; // riding consumes battery
        if (batteryPercentage < 0) batteryPercentage = 0;
    }

    @Override
    public void charge() {
        batteryPercentage = 100;
        System.out.println(getModel() + " fully charged (100%).");
    }

    @Override
    public int getBatteryPercentage() {
        return batteryPercentage;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo() + " | Battery: " + batteryPercentage + "%";
    }
}
