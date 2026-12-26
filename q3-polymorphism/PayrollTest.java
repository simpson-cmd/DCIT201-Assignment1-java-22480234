import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Mensah", "STF-001", 4500.0),
            new HourlyEmployee("Kwesi Owusu", "STF-002", 30.0, 175.0),
            new CommissionEmployee("Efia Boateng", "STF-003", 2000.0, 18000.0, 0.05),
            new Intern("Yaw Darko", "STF-004")
        };

        System.out.println("--- Staff Payroll ---");
        for (Employee emp : staff) {
            System.out.println(emp);
        }

        System.out.printf(Locale.US, "%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[2];
        System.out.printf(Locale.US, "Default bonus (10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf(Locale.US, "Custom bonus (15%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("\n--- Descriptions ---");
        for (Employee emp : staff) {
            System.out.println(Payroll.describe(emp));
        }
    }
}