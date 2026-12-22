public class MoMoWallet {
    private final String accountNumber;
    private String accountHolder;
    private double balance;
    private String pin;

    public MoMoWallet(String accountNumber, String accountHolder,
                       String pin, double openingBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }

        this.accountNumber = accountNumber.trim();
        this.accountHolder = accountHolder.trim();
        this.pin = pin;
        this.balance = openingBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        this.accountHolder = accountHolder.trim();
    }

    public boolean deposit(double amount) {
        if (!isPositiveAmount(amount)) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount, String suppliedPin) {
        if (!isPositiveAmount(amount)
                || !pin.equals(suppliedPin)
                || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer(MoMoWallet recipient, double amount,
                            String suppliedPin) {
        if (recipient == null
                || recipient == this
                || !isPositiveAmount(amount)
                || !pin.equals(suppliedPin)
                || amount > balance) {
            return false;
        }

        balance -= amount;
        recipient.receiveTransfer(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        pin = newPin;
        return true;
    }

    private void receiveTransfer(double amount) {
        balance += amount;
    }

    private static boolean isPositiveAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    public static void main(String[] args) {
        MoMoWallet sender = new MoMoWallet(
                "0240000001", "Ama Mensah", "1234", 100.00);
        MoMoWallet recipient = new MoMoWallet(
                "0240000002", "Kofi Mensah", "5678", 20.00);

        sender.deposit(50);
        sender.withdraw(30, "1234");
        sender.transfer(recipient, 25, "1234");

        System.out.printf("%s balance: GHS %.2f%n",
                sender.getAccountHolder(), sender.getBalance());
        System.out.printf("%s balance: GHS %.2f%n",
                recipient.getAccountHolder(), recipient.getBalance());
    }
}