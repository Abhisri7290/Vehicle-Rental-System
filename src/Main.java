import java.util.List;
import java.util.Scanner;

public class Main {
	
	
	
	
    private static RentalSystem system = new RentalSystem();
    private static Scanner sc = new Scanner(System.in);
    private static int customerCounter = 1;

 // ================= TEXT EFFECTS =================

    static final String reset     = "\u001B[0m";
    static final String bold      = "\u001B[1m";
    static final String dim       = "\u001B[2m";
    static final String italic    = "\u001B[3m";
    static final String underline = "\u001B[4m";
    static final String blink     = "\u001B[5m";
    static final String reverse   = "\u001B[7m";
    static final String strike    = "\u001B[9m";


    // ================= COLORS =================

    static final String black  = "\u001B[30m";
    static final String red    = "\u001B[31m";
    static final String green  = "\u001B[32m";
    static final String yellow = "\u001B[33m";
    static final String blue   = "\u001B[34m";
    static final String purple = "\u001B[35m";
    static final String cyan   = "\u001B[36m";
    static final String white  = "\u001B[37m";


    // ================= BRIGHT COLORS =================

    static final String brightRed    = "\u001B[91m";
    static final String brightGreen  = "\u001B[92m";
    static final String brightYellow = "\u001B[93m";
    static final String brightBlue   = "\u001B[94m";
    static final String brightPurple = "\u001B[95m";
    static final String brightCyan   = "\u001B[96m";
    static final String brightWhite  = "\u001B[97m";


    // ================= BACKGROUNDS =================

    static final String bgblack  = "\u001B[40m";
    static final String bgred    = "\u001B[41m";
    static final String bggreen  = "\u001B[42m";
    static final String bgyellow = "\u001B[43m";
    static final String bgblue   = "\u001B[44m";
    static final String bgpurple = "\u001B[45m";
    static final String bgcyan   = "\u001B[46m";
    static final String bgwhite  = "\u001B[47m";


    // ================= BRIGHT BACKGROUNDS =================

    static final String bgBrightRed    = "\u001B[101m";
    static final String bgBrightGreen  = "\u001B[102m";
    static final String bgBrightYellow = "\u001B[103m";
    static final String bgBrightBlue   = "\u001B[104m";
    static final String bgBrightPurple = "\u001B[105m";
    static final String bgBrightCyan   = "\u001B[106m";
    static final String bgBrightWhite  = "\u001B[107m";


    // ================= CURSOR =================

    static final String clearScreen = "\u001B[2J";
    static final String clearLine   = "\u001B[2K";
    static final String cursorHome  = "\u001B[H";
    static final String hideCursor  = "\u001B[?25l";
    static final String showCursor  = "\u001B[?25h";
    
    
    public static void main(String[] args) {
        seedData();
        boolean running = true;

        System.out.println(brightCyan + bold);

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                                                      ║");
        System.out.println("║          🚗  VEHICLE RENTAL SYSTEM  🚙               ║");
        System.out.println("║                                                      ║");
        System.out.println("║             RENT • RIDE • RETURN                     ║");
        System.out.println("║                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");

        System.out.println(reset);
        
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": registerCustomer(); break;
                case "2": viewAvailableVehicles(); break;
                case "3": viewAllVehicles(); break;
                case "4": rentVehicle(); break;
                case "5": returnVehicle(); break;
                case "6": viewAllTransactions(); break;
                case "7": adminAddVehicle(); break;
                case "8": adminRemoveVehicle(); break;
                case "9": chargeElectricScooty(); break;
                case "0":
                    running = false;
                    System.out.println("Thank you for using the Vehicle Rental System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
    	System.out.println("\n" + bgblue + brightWhite + bold +
    	        "              VEHICLE RENTAL SYSTEM              " +
    	        reset);

    	System.out.println(brightCyan + bold +
    	        "--------------- MENU ---------------" + reset);

    	System.out.println(brightGreen + bold +
    	        "1. " + reset + green + "Register Customer" + reset);

    	System.out.println(brightCyan + bold +
    	        "2. " + reset + cyan + "View Available Vehicles" + reset);

    	System.out.println(brightBlue + bold +
    	        "3. " + reset + blue + "View All Vehicles (with status)" + reset);

    	System.out.println(brightGreen + bold +
    	        "4. " + reset + green + "Rent a Vehicle" + reset);

    	System.out.println(brightYellow + bold +
    	        "5. " + reset + yellow + "Return a Vehicle" + reset);

    	System.out.println(brightPurple + bold +
    	        "6. " + reset + purple + "View All Transactions / Bills" + reset);

    	System.out.println(bgBrightYellow + black + bold +
    	        "7. [Admin] Add Vehicle" + reset);

    	System.out.println(bgBrightRed + brightWhite + bold +
    	        "8. [Admin] Remove Vehicle" + reset);

    	System.out.println(bgBrightCyan + black + bold +
    	        "9. Charge an Electric Scooty" + reset);

    	System.out.println(brightRed + bold +
    	        "0. Exit" + reset);

    	System.out.print("\n" + brightRed + bold +
    	        "➜ Enter choice: " + reset);
    }

    private static void seedData() {
        system.addVehicle(new Bike("B01", "Honda", "Shine", 30));
        system.addVehicle(new Bike("B02", "Royal Enfield", "Classic 350", 60));
        system.addVehicle(new Scooty("S01", "TVS", "Jupiter", 25));
        system.addVehicle(new ElectricScooty("E01", "Ather", "450X", 35));
        system.addVehicle(new Car("C01", "Maruti", "Swift", 150, 5));
        system.addVehicle(new Car("C02", "Hyundai", "Creta", 220, 5));

        Admin admin = new Admin("A01", "System Admin");
        System.out.println("(Seeded " + system.getAllVehicles().size() + " vehicles by " + admin.getName() + ")");
    }

    private static void registerCustomer() {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter license number: ");
        String license = sc.nextLine().trim();
        String phone ; 
        while (true) {
            System.out.print("Enter phone number: ");
            phone = sc.nextLine();

            if (phone.matches("\\d{10}")) {
                break;
            }

            System.out.println("Invalid phone number! Enter exactly 10 digits.");
        }

        String custId = "CUS" + String.format("%03d", customerCounter++);
        Customer customer = new Customer(custId, name, license, phone);
        system.registerCustomer(customer);

        System.out.println("Registered successfully! Your Customer ID is: " + custId);
    }

    private static void viewAvailableVehicles() {
        List<Vehicle> available = system.getAvailableVehicles();
        if (available.isEmpty()) {
            System.out.println("No vehicles currently available.");
            return;
        }
        System.out.println("---- Available Vehicles ----");
        for (Vehicle v : available) {
            System.out.println(v.displayInfo());
        }
    }

    private static void viewAllVehicles() {
        List<Vehicle> all = system.getAllVehicles();
        if (all.isEmpty()) {
            System.out.println("No vehicles in the system.");
            return;
        }
        System.out.println("---- All Vehicles ----");
        for (Vehicle v : all) {
            System.out.println(v.displayInfo());
        }
    }

    private static void rentVehicle() {
        System.out.print("Enter your Customer ID (or 0 to cancel): ");
        String custId = sc.nextLine().trim();
        if (custId.equals("0")) return;

        System.out.print("Enter Vehicle ID to rent: ");
        String vehId = sc.nextLine().trim();

        System.out.print("Enter number of hours: ");
        int hours;
        try {
            hours = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number of hours.");
            return;
        }

        try {
            RentalTransaction txn = system.rentVehicle(custId, vehId, hours);
            System.out.println("Booking confirmed!");
            System.out.println(txn);
        } catch (VehicleNotAvailableException | InvalidCustomerException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    private static void returnVehicle() {
        System.out.print("Enter Vehicle ID to return: ");
        String vehId = sc.nextLine().trim();
        try {
            RentalTransaction txn = system.returnVehicle(vehId);
            System.out.println("Vehicle returned successfully.");
            if (txn != null) {
                System.out.println("Final bill: " + txn);
            }
        } catch (VehicleNotAvailableException e) {
            System.out.println("Return failed: " + e.getMessage());
        }
    }

    private static void viewAllTransactions() {
        List<RentalTransaction> txns = system.getAllTransactions();
        if (txns.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("---- All Transactions ----");
        for (RentalTransaction t : txns) {
            System.out.println(t);
        }
    }

    private static void adminAddVehicle() {
        Admin admin = new Admin("A01", "System Admin");
        System.out.print("Vehicle type (bike/scooty/escooty/car): ");
        String type = sc.nextLine().trim().toLowerCase();
        System.out.print("Vehicle ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Brand: ");
        String brand = sc.nextLine().trim();
        System.out.print("Model: ");
        String model = sc.nextLine().trim();
        System.out.print("Rent per hour: ");
        double rent;
        try {
            rent = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid rent amount.");
            return;
        }

        Vehicle vehicle;
        switch (type) {
            case "bike":
                vehicle = new Bike(id, brand, model, rent);
                break;
            case "scooty":
                vehicle = new Scooty(id, brand, model, rent);
                break;
            case "escooty":
                vehicle = new ElectricScooty(id, brand, model, rent);
                break;
            case "car":
                System.out.print("Seating capacity: ");
                int seats;
                try {
                    seats = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid seating capacity.");
                    return;
                }
                vehicle = new Car(id, brand, model, rent, seats);
                break;
            default:
                System.out.println("Unknown vehicle type.");
                return;
        }
        admin.addVehicle(system, vehicle);
    }

    private static void adminRemoveVehicle() {

        Admin admin = new Admin("A01", "System Admin");

        System.out.print("Enter Vehicle ID to remove: ");

        String id = sc.nextLine().trim();

        admin.removeVehicle(system, id);
    }
    
    private static void chargeElectricScooty() {
        System.out.print("Enter Electric Scooty ID: ");
        String id = sc.nextLine().trim();
        Vehicle v = system.getVehicleById(id);
        if (v instanceof Chargeable) {
            ((Chargeable) v).charge();
        } else {
            System.out.println(id + " is not an electric/chargeable vehicle.");
        }
    }
}
