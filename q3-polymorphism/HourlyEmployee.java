public class HourlyEmployee extends Employee {
    private static final double REGULAR_HOURS = 160.0;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Hourly rate and hours worked must be non-negative.");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= REGULAR_HOURS) {
            return hoursWorked * hourlyRate;
        }
        double overtimeHours = hoursWorked - REGULAR_HOURS;
        return (REGULAR_HOURS * hourlyRate) + (overtimeHours * hourlyRate * OVERTIME_MULTIPLIER);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}