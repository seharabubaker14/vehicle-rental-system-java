import java.util.ArrayList;

public class RentalSystem {
    
    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    public void registerVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void checkOut(String id) throws RentalException {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equals(id)) {
                if (!v.isAvailable()) {
                    throw new RentalException("Already rented!");
                }
                v.setAvailable(false);
                System.out.println(id + " checked out.");
                return;
            }
        }
        throw new RentalException("ID not found.");
    }

    
    public void returnVehicle(String id, int hours) throws RentalException {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equals(id)) {
                if (v.isAvailable()) {
                    throw new RentalException("This wasn't even rented.");
                }
                v.setAvailable(true);
                double cost = v.calculateCost(hours);
                System.out.println("Return successful. Total: £" + cost);
                return;
            }
        }
        throw new RentalException("ID not found.");
    }
}