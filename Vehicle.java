public abstract class Vehicle {
    private String vehicleId;
    private String name;
    private boolean available;

    public Vehicle(String vehicleId, String name) {
        this.vehicleId = vehicleId;
        this.name = name;
        this.available = true;
    }

    // Standardized getters to match RentalSystem
    public String getVehicleId() { return vehicleId; } 
    public String getName() { return name; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // These must be inside the class braces
    public abstract double calculateCost(int hours);
    public abstract String getDescription();
    
    @Override
    public String toString() {
        return String.format("[%s] %s | %s",
            vehicleId, getDescription(), available ? "Available" : "Rented");
    }
}
