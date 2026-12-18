public class Escooter extends Vehicle {

    private static final double HOURLY_RATE = 3.00;
    private double maxSpeed;

    public Escooter(String vehicleId, String name, double maxSpeed) {
        super(vehicleId, name);
        this.maxSpeed = maxSpeed;
    }

    @Override
    public double calculateCost(int hours) {
        return HOURLY_RATE * hours;
    }

    @Override
    public String getDescription() {
        return "E-Scooter (Max Speed: " + maxSpeed + "mph)";
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }
}