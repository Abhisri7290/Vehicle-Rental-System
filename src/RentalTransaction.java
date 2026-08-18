import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RentalTransaction {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private String transactionId;
    private Customer customer;
    private Vehicle vehicle;
    private int hoursBooked;
    private double totalBill;
    private LocalDateTime bookedAt;
    private boolean returned;

    public RentalTransaction(String transactionId, Customer customer, Vehicle vehicle, int hoursBooked) {
        this.transactionId = transactionId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.hoursBooked = hoursBooked;
        this.totalBill = vehicle.calculateRent(hoursBooked);
        this.bookedAt = LocalDateTime.now();
        this.returned = false;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public double getTotalBill() {
        return totalBill;
    }

    public boolean isReturned() {
        return returned;
    }

    public void markReturned() {
        this.returned = true;
    }

    @Override
    public String toString() {
        return String.format("TXN[%s] %s rented %s (%s %s) for %dh -> Rs.%.2f | Booked: %s | %s",
                transactionId, customer.getName(), vehicle.getVehicleId(),
                vehicle.getBrand(), vehicle.getModel(), hoursBooked, totalBill,
                bookedAt.format(FMT), returned ? "RETURNED" : "ACTIVE");
    }
}
