import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsMessage = "Reminder: End-of-semester examinations begin next Monday at 8:00 AM. "
                + "Please bring your student ID card, examination timetable printout, and approved stationery "
                + "to your assigned lecture hall at least thirty minutes early.";

        service.add(new SmsNotification("0244123456", "Quiz 2 is tomorrow at 10 AM."));
        service.add(new SmsNotification("0559876543", longSmsMessage));
        service.add(new SmsNotification("12345", "Invalid SMS recipient test."));
        service.add(new EmailNotification("student@ug.edu.gh", "Registration deadline extended."));
        service.add(new EmailNotification("bad-email", "Invalid email test."));
        service.add(new PushNotification("tok_abc123xyz9", "New grades posted on portal."));
        service.add(new PushNotification("tok_short", "Invalid push token test."));

        System.out.println("--- Sending Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf(Locale.US, "Total Valid Notification Cost: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-28 08:00");
    }
}