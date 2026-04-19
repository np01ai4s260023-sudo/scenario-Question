public class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;
    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(holderName + " deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(holderName + " withdrew: $" + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }
    public void displayBalance() {
        System.out.println("Account [" + accountNumber + "] | Holder: " + holderName + " | Balance: $" + balance);
    }
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("ACC001", "Alice", 1000.00);
        BankAccount account2 = new BankAccount("ACC002", "Bob", 500.00);
        account1.deposit(500.00);
        account1.withdraw(200.00);

        account2.deposit(300.00);
        account2.withdraw(100.00);
        System.out.println("\n--- Final Balances ---");
        account1.displayBalance();
        account2.displayBalance();
    }
}