public class Taxi extends Vehicle {
    private static final int TAXI_CAPACITY = 4;
    private static final double AC_MULTIPLIER = 1.20;
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * AC_MULTIPLIER : fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
