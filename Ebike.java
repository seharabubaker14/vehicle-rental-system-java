public class Ebike extends Vehicle {

    private static final double HOURLY_RATE = 2.50;
    private int batteryLevel;

    public Ebike(String vehicleId, String name, int batteryLevel) {
        super(vehicleId, name);
        this.batteryLevel = batteryLevel;
    }

    @Override
    public double calculateCost(int hours) {
        return HOURLY_RATE * hours;
    }

    @Override
    public String getDescription() {
        return "E-Bike (Battery: " + batteryLevel + "%)";
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }
}