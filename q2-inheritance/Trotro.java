public class Trotro extends Vehicle {
    private static final double TROTRO_RATE_PER_KM = 0.80;
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        if (route == null || route.isBlank()) {
            throw new IllegalArgumentException("Route is required.");
        }
        this.route = route.trim();
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        validateKm(km);
        return baseFare + TROTRO_RATE_PER_KM * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}