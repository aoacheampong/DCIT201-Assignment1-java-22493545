// Name: Andy Acheampong Opoku
// Student ID: 22493545
// Question 1: Encapsulation

public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be 4 digits");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;

        balance = 0.0;
        withdrawnToday = 0.0;
        transactionCount = 0;
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {

        if (!pin.equals(enteredPin)) {
            return false;
        }

        if (amount <= 0) {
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

    public boolean transfer(MoMoWallet to, double amount, String enteredPin) {

        if (to == null || to == this) {
            return false;
        }

        if (!withdraw(amount, enteredPin)) {
            return false;
        }

        if (!to.deposit(amount)) {
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;

            return false;
        }

        return true;
    }

    public boolean changePin(String oldPin, String newPin) {

        if (!pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        pin = newPin;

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

        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }

    @Override
    public String toString() {

        return String.format(
                "%s (%s): GHS %.2f",
                ownerName,
                getMaskedPhone(),
                balance
        );
    }
}