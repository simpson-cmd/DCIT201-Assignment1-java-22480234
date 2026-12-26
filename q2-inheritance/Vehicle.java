import java.util.Locale;

public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration number is required.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }
        if (baseFare < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative.");
        }

        this.registrationNumber = registrationNumber.trim();
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        validateKm(km);
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return String.format(Locale.US, "Reg: %s | Capacity: %d", registrationNumber, capacity);
    }

    protected static void validateKm(double km) {
        if (Double.isNaN(km) || Double.isInfinite(km) || km < 0) {
            throw new IllegalArgumentException("Distance must be a non-negative finite number.");
        }
    }
}