import java.util.Locale;

public class SmsNotification extends Notification implements Schedulable {
    private static final int SMS_SEGMENT_SIZE = 160;
    private static final double COST_PER_SEGMENT = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        if (length == 0) {
            return 0.0;
        }
        int segments = (length + SMS_SEGMENT_SIZE - 1) / SMS_SEGMENT_SIZE;
        return segments * COST_PER_SEGMENT;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format(Locale.US, "Scheduled [SMS] to %s for %s",
                getRecipient(), dateTime);
    }
}