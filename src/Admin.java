public class Admin {
    private String adminId;
    private String name;

    public Admin(String adminId, String name) {
        this.adminId = adminId;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addVehicle(RentalSystem system, Vehicle vehicle) {
        system.addVehicle(vehicle);
        System.out.println("Admin " + name + " added vehicle: " + vehicle.getVehicleId());
    }

    public boolean removeVehicle(RentalSystem system, String vehicleId) {

        boolean removed = system.removeVehicle(vehicleId);

        if (removed) {
            System.out.println("Admin " + name + " removed vehicle: " + vehicleId);
        }

        return removed;
    }
}
