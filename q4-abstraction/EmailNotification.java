import java.util.Locale;

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        int atIndex = recipient.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        int dotAfterAt = recipient.indexOf('.', atIndex + 1);
        return dotAfterAt > atIndex + 1 && dotAfterAt < recipient.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format(Locale.US, "Scheduled [Email] to %s for %s",
                getRecipient(), dateTime);
    }
}