public class Car extends FourWheeler {

    public Car(String vehicleId, String brand, String model, double rentPerHour, int seatingCapacity) {
        super(vehicleId, brand, model, rentPerHour, seatingCapacity);
    }

    @Override
    public double calculateRent(int hours) {
        double rent = hours * getRentPerHour();
        // Cars have a minimum 4-hour billing slab
        if (hours < 4) {
            rent = 4 * getRentPerHour();
        }
        return rent;
    }

    @Override
    public String getCategory() {
        return "CAR";
    }
}
