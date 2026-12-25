import java.util.Locale;

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private final String phoneNumber;
    private String ownerName;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name is required.");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }

        this.ownerName = ownerName.trim();
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }
        if (!isValidAmount(amount)) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!isValidAmount(amount)) {
            return false;
        }
        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }
        if (amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        // Uses this wallet's withdraw() (counts as 1 transaction for sender)
        // and the receiver's deposit() (counts as 1 transaction for receiver)
        if (!this.withdraw(amount, pin)) {
            return false;
        }
        if (!to.deposit(amount)) {
            // Rollback if receiver deposit fails
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }
        if (!isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }

    private boolean isValidAmount(double amount) {
        return !Double.isNaN(amount) && !Double.isInfinite(amount) && amount > 0.0;
    }

    private static boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber != null && phoneNumber.matches("0\\d{9}");
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }
}