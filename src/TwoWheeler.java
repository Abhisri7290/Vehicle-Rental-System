// Intermediate abstract class -> shared behaviour for all 2-wheelers (INHERITANCE)
public abstract class TwoWheeler extends Vehicle implements Rentable {

    public TwoWheeler(String vehicleId, String brand, String model, double rentPerHour) {
        super(vehicleId, brand, model, rentPerHour);
    }

    @Override
    public void rent(Customer customer) throws VehicleNotAvailableException {
        if (!isAvailable()) {
            throw new VehicleNotAvailableException(
                    getVehicleId() + " (" + getModel() + ") is already rented out.");
        }
        setAvailable(false);
        System.out.println(customer.getName() + " rented 2-wheeler: " + getModel());
    }

    @Override
    public void returnVehicle() {
        setAvailable(true);
        System.out.println(getModel() + " has been returned to the yard.");
    }
}
