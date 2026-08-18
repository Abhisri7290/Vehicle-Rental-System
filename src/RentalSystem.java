import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RentalSystem {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Map<String, Customer> customers = new HashMap<>();
    private List<RentalTransaction> transactions = new ArrayList<>();
    private int transactionCounter = 1;

    // ---- Vehicle inventory ----
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public boolean removeVehicle(String vehicleId) {

        Vehicle vehicle = findVehicle(vehicleId);

        if (vehicle == null) {
            System.out.println("No vehicle found with ID: " + vehicleId);
            return false;
        }

        if (!vehicle.isAvailable()) {
            System.out.println("Vehicle " + vehicleId + " is currently rented out.");
            System.out.println("Cannot remove a rented vehicle.");
            return false;
        }

        vehicles.remove(vehicle);
        return true;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicles;
    }

    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> available = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) available.add(v);
        }
        return available;
    }

    private Vehicle findVehicle(String vehicleId) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(vehicleId)) return v;
        }
        return null;
    }

    // ---- Customers ----
    public void registerCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }

    public Customer findCustomer(String customerId) throws InvalidCustomerException {
        Customer c = customers.get(customerId);
        if (c == null) {
            throw new InvalidCustomerException("No customer found with ID: " + customerId);
        }
        return c;
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }

    // ---- Renting workflow ----
    public RentalTransaction rentVehicle(String customerId, String vehicleId, int hours)
            throws VehicleNotAvailableException, InvalidCustomerException {

        Customer customer = findCustomer(customerId);
        Vehicle vehicle = findVehicle(vehicleId);

        if (vehicle == null) {
            throw new VehicleNotAvailableException("No vehicle found with ID: " + vehicleId);
        }


        Rentable rentable = (Rentable) vehicle;
        rentable.rent(customer);

        String txnId = "TXN" + String.format("%03d", transactionCounter++);
        RentalTransaction txn = new RentalTransaction(txnId, customer, vehicle, hours);
        transactions.add(txn);
        return txn;
    }

    public RentalTransaction returnVehicle(String vehicleId) throws VehicleNotAvailableException {
        Vehicle vehicle = findVehicle(vehicleId);
        if (vehicle == null) {
            throw new VehicleNotAvailableException("No vehicle found with ID: " + vehicleId);
        }
        if (vehicle.isAvailable()) {
            throw new VehicleNotAvailableException(vehicleId + " was not currently rented out.");
        }

        Rentable rentable = (Rentable) vehicle;
        rentable.returnVehicle();

        RentalTransaction activeTxn = null;
        for (RentalTransaction t : transactions) {
            if (t.getVehicle().getVehicleId().equalsIgnoreCase(vehicleId) && !t.isReturned()) {
                activeTxn = t;
            }
        }
        if (activeTxn != null) {
            activeTxn.markReturned();
        }
        return activeTxn;
    }

    public List<RentalTransaction> getAllTransactions() {
        return transactions;
    }

    public Vehicle getVehicleById(String vehicleId) {
        return findVehicle(vehicleId);
    }
}
