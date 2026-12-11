package banking;

public class BankAccount {

    // Attributes
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default Constructor
    public BankAccount() {
        this("ACC001", "Unknown", "Savings", 0.0);
    }

    // Parameterised Constructor
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }

        if (!"Savings".equalsIgnoreCase(accountType)
                && !"Current".equalsIgnoreCase(accountType)) {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Account holder cannot be empty.");
        }
    }

    public void setAccountType(String accountType) {
        if ("Savings".equalsIgnoreCase(accountType)
                || "Current".equalsIgnoreCase(accountType)) {
            this.accountType = accountType;
        } else {
            System.out.println("Invalid account type.");
        }
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    // Display Account Details
    public void displayAccountDetails() {
        System.out.println("\n--- ACCOUNT DETAILS ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

}