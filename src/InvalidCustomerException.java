// Custom checked exception thrown when a customer ID is not found / invalid
public class InvalidCustomerException extends Exception {
    public InvalidCustomerException(String message) {
        super(message);
    }
}
