import java.util.Locale;

public class Payroll {
    private Payroll() {
    }

    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Employee employee : staff) {
            if (employee != null) {
                total += employee.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        if (e == null) {
            throw new IllegalArgumentException("Employee is required.");
        }
        if (percent < 0) {
            throw new IllegalArgumentException("Bonus percentage cannot be negative.");
        }
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e == null) {
            return "No employee record.";
        }
        if (e instanceof HourlyEmployee hourly) {
            return String.format(Locale.US, "%s worked %.1f hours.",
                    hourly.getName(), hourly.getHoursWorked());
        }
        if (e instanceof CommissionEmployee commission) {
            return String.format(Locale.US, "%s sold GHS %.2f.",
                    commission.getName(), commission.getSalesTotal());
        }
        return String.format(Locale.US, "%s is on a fixed amount (GHS %.2f).",
                e.getName(), e.calculatePay());
    }
}