public class Main {
    public static void main(String[] args) {

        RentalSystem system = new RentalSystem();

        
        system.registerVehicle(new Bicycle("00001B", "City Bike"));
        system.registerVehicle(new Ebike("00001EB", "Electric Bike", 80));
        system.registerVehicle(new Escooter("00001ES", "Electric Scooter", 15.5));

        try {
            System.out.println("--- Testing Checkout ---");
            system.checkOut("00001B");

            System.out.println("--- Testing Return ---");
           
            system.returnVehicle("00001B", 3); 

        } catch (RentalException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
