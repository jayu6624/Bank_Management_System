
abstract class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Encapsulation
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    
    abstract void calculateInterest();
}


class SavingsAccount extends BankAccount {
    public SavingsAccount(String name, double balance) {
        super(name, balance);
    }

    @Override
    void calculateInterest() {
        double interest = getBalance() * 0.04;
        System.out.println("Savings Account Interest: " + interest);
    }
}

class CurrentAccount extends BankAccount {
    public CurrentAccount(String name, double balance) {
        super(name, balance);
    }

    @Override
    void calculateInterest() {
        System.out.println("Current Account has no interest.");
    }
}


public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount("Jaydeep", 5000);
        BankAccount acc2 = new CurrentAccount("Raj", 10000);

        acc1.deposit(2000);
        acc1.withdraw(1000);
        acc1.calculateInterest();

        acc2.deposit(3000);
        acc2.calculateInterest();
    }
}
