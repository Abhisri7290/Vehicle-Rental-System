
public interface Rentable {
    void rent(Customer customer) throws VehicleNotAvailableException;
    void returnVehicle();
}
