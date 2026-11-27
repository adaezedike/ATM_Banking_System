
public class BankAccount {
    private double balance;
    private static int nextAccountNumber = 10001;
    private int accountNumber;

    public BankAccount(double balance) {
        this.accountNumber = nextAccountNumber++;

        if (balance < 0) {
            System.out.println("Initial balance cannot be negative.");
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }
    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid deposit amount.");
            return false;
        }

        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return false;
        }

        balance -= amount;
        return true;
    }
}
