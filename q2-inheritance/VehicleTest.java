import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        double distanceKm = 20.0;

        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GW-4321-24", 10.0, true),
            new IntercityBus("GT-7788-23", 45, 25.0, "STC"),
            new VipBus("GE-9090-24", 35, 30.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : fleet) {
            double fare = vehicle.calculateFare(distanceKm);
            System.out.printf(Locale.US, "%s | %.0fkm Fare: GHS %.2f%n",
                    vehicle.getDetails(), distanceKm, fare);
        }
    }
}