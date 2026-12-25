// Name: Eliza Maame Yaa Dansoa Appiah 
// Student ID: 22456519
// Question: 1 - Encapsulation

public class MoMoWallet {

    // Private fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;

    // Constructor
public MoMoWallet(String ownerName, String phoneNumber, String pin) {

    // Validate phone number
    if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
        throw new IllegalArgumentException("Invalid phone number");
    }

    // Validate PIN
    if (pin == null || !pin.matches("\\d{4}")) {
        throw new IllegalArgumentException("PIN must contain exactly 4 digits");
    }

    // Initialize wallet details
    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balance = 0.0;
    this.withdrawnToday = 0.0;
    this.transactionCount = 0;
}

    // Deposit money into wallet
public boolean deposit(double amount) {

    if (amount <= 0) {
        return false;
    }

    balance = balance + amount;
    transactionCount++;

    return true;
}
    
    // Withdraw money from wallet
public boolean withdraw(double amount, String pin) {

    // Check PIN
    if (!this.pin.equals(pin)) {
        return false;
    }

    // Check withdrawal amount
    if (amount <= 0) {
        return false;
    }

    // Check wallet balance
    if (amount > balance) {
        return false;
    }

    // Check daily withdrawal limit
    if (withdrawnToday + amount > DAILY_LIMIT) {
        return false;
    }

    // Complete withdrawal
    balance = balance - amount;
    withdrawnToday = withdrawnToday + amount;
    transactionCount++;

    return true;
}
   
    // Transfer money to another wallet
public boolean transfer(MoMoWallet to, double amount, String pin) {

    if (to == null || to == this) {
        return false;
    }

    if (withdraw(amount, pin)) {
        to.deposit(amount);
        return true;
    }

    return false;
}
    
    // Change wallet PIN
public boolean changePin(String oldPin, String newPin) {

    // Check whether the old PIN is correct
    if (!this.pin.equals(oldPin)) {
        return false;
    }

    // Check whether the new PIN has exactly 4 digits
    if (newPin == null || !newPin.matches("\\d{4}")) {
        return false;
    }

    // Update PIN
    this.pin = newPin;

    return true;
}

    // Getter methods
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
    return String.format("%s (%s): GHS %.2f",
            ownerName, getMaskedPhone(), balance);
}
}
