public class Bicycle extends Vehicle {

    private static final double HOURLY_RATE = 1.50;

    public Bicycle(String vehicleId, String name) {
        super(vehicleId, name);
    }

    @Override
    public double calculateCost(int hours) {
        return HOURLY_RATE * hours;
    }

    @Override
    public String getDescription() {
        return "Bicycle";
    }
}