// Intermediate abstract class -> shared behaviour for all 4-wheelers (INHERITANCE)
public abstract class FourWheeler extends Vehicle implements Rentable {

    private int seatingCapacity;

    public FourWheeler(String vehicleId, String brand, String model, double rentPerHour, int seatingCapacity) {
        super(vehicleId, brand, model, rentPerHour);
        this.seatingCapacity = seatingCapacity;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    @Override
    public void rent(Customer customer) throws VehicleNotAvailableException {
        if (!isAvailable()) {
            throw new VehicleNotAvailableException(
                    getVehicleId() + " (" + getModel() + ") is already rented out.");
        }
        setAvailable(false);
        System.out.println(customer.getName() + " rented 4-wheeler: " + getModel());
    }

    @Override
    public void returnVehicle() {
        setAvailable(true);
        System.out.println(getModel() + " has been returned to the yard.");
    }
}
