/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 1 - Encapsulation
 */

public class MoMoWallet {
    private static final int MAX_PIN_ATTEMPTS = 3;

    private String ownerName;
    private String phoneNumber;
    private double balance;
    private String pin;
    private double dailyLimit;
    private double dailySpent;
    private int failedPinAttempts;
    private boolean locked;

    public MoMoWallet(String ownerName, String phoneNumber, String pin, double initialBalance, double dailyLimit) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        if (!isValidPinFormat(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        if (dailyLimit <= 0) {
            throw new IllegalArgumentException("Daily limit must be greater than zero.");
        }

        this.ownerName = ownerName.trim();
        this.phoneNumber = phoneNumber.trim();
        this.pin = pin;
        this.balance = initialBalance;
        this.dailyLimit = dailyLimit;
        this.dailySpent = 0.0;
        this.failedPinAttempts = 0;
        this.locked = false;
    }

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this(ownerName, phoneNumber, pin, 0.0, 5000.0);
    }

    private boolean isValidPinFormat(String candidate) {
        return candidate != null && candidate.matches("\\d{4}");
    }

    public boolean verifyPin(String enteredPin) {
        if (locked) {
            System.out.println("Wallet is locked due to too many failed PIN attempts.");
            return false;
        }
        if (this.pin.equals(enteredPin)) {
            failedPinAttempts = 0;
            return true;
        }
        failedPinAttempts++;
        int remaining = MAX_PIN_ATTEMPTS - failedPinAttempts;
        if (failedPinAttempts >= MAX_PIN_ATTEMPTS) {
            locked = true;
            System.out.println("Incorrect PIN. Wallet is now LOCKED.");
        } else {
            System.out.println("Incorrect PIN. Attempts remaining: " + remaining);
        }
        return false;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed: amount must be greater than 0.");
            return false;
        }
        balance += amount;
        System.out.printf("Deposited GHS %.2f to %s. New balance: GHS %.2f%n", amount, ownerName, balance);
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!verifyPin(enteredPin)) {
            return false;
        }
        if (amount <= 0) {
            System.out.println("Withdrawal failed: amount must be greater than 0.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Withdrawal failed: insufficient balance.");
            return false;
        }
        if (dailySpent + amount > dailyLimit) {
            System.out.println("Withdrawal failed: exceeds daily limit.");
            return false;
        }
        balance -= amount;
        dailySpent += amount;
        System.out.printf("Withdrew GHS %.2f from %s. New balance: GHS %.2f%n", amount, ownerName, balance);
        return true;
    }

    public boolean sendMoney(MoMoWallet recipient, double amount, String enteredPin) {
        if (recipient == null) {
            System.out.println("Transfer failed: recipient wallet is null.");
            return false;
        }
        if (recipient == this) {
            System.out.println("Transfer failed: cannot send money to the same wallet.");
            return false;
        }
        if (!verifyPin(enteredPin)) {
            return false;
        }
        if (amount <= 0) {
            System.out.println("Transfer failed: amount must be greater than 0.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Transfer failed: insufficient balance.");
            return false;
        }
        if (dailySpent + amount > dailyLimit) {
            System.out.println("Transfer failed: exceeds daily limit.");
            return false;
        }

        balance -= amount;
        dailySpent += amount;
        recipient.balance += amount;
        System.out.printf("Sent GHS %.2f from %s to %s. Sender balance: GHS %.2f%n",
                amount, ownerName, recipient.ownerName, balance);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!verifyPin(oldPin)) {
            return false;
        }
        if (!isValidPinFormat(newPin)) {
            System.out.println("PIN change failed: new PIN must be exactly 4 digits.");
            return false;
        }
        this.pin = newPin;
        System.out.println("PIN updated successfully for " + ownerName + ".");
        return true;
    }

    public void resetDailySpent() {
        this.dailySpent = 0.0;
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

    public double getDailyLimit() {
        return dailyLimit;
    }

    public double getDailySpent() {
        return dailySpent;
    }

    public boolean isLocked() {
        return locked;
    }

    @Override
    public String toString() {
        return String.format("MoMoWallet{owner='%s', phone='%s', balance=GHS %.2f, dailySpent=GHS %.2f/%.2f, locked=%s}",
                ownerName, phoneNumber, balance, dailySpent, dailyLimit, locked);
    }
}
