// Custom checked exception thrown when a requested vehicle cannot be rented
public class VehicleNotAvailableException extends Exception {
    public VehicleNotAvailableException(String message) {
        super(message);
    }
}
