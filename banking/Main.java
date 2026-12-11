package banking;

public class Main {

    public static void main(String[] args) {

        // Creating accounts using constructors
        BankAccount account1 = new BankAccount();

        BankAccount account2 = new BankAccount(
            "ACC102",
            "John Kamau",
            "Savings",
            5000
        );

        // Accessing information using getters
        System.out.println("Account Number: " + account2.getAccountNumber());
        System.out.println("Account Holder: " + account2.getAccountHolder());
        System.out.println("Account Type: " + account2.getAccountType());
        System.out.println("Balance: " + account2.getBalance());

        // Modifying attributes using setters
        account1.setAccountHolder("James Mwangi");
        account2.setAccountType("Current");

        // Depositing money
        System.out.println("\n--- DEPOSIT TESTS ---");

        account2.deposit(2000);
        account2.deposit(-500);

        // Withdrawing money
        System.out.println("\n--- WITHDRAWAL TESTS ---");

        account2.withdraw(1000);
        account2.withdraw(10000);
        account2.withdraw(-200);

        // Displaying account details
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        // Testing invalid initial balance
        System.out.println("\n--- INVALID ACCOUNT TEST ---");

        try {
            BankAccount account3 = new BankAccount(
                "ACC103",
                "Mary Wanjiku",
                "Savings",
                -1000
            );
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

}