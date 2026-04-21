abstract class Account {
    protected double balance;

    Account(double balance) {
        this.balance = balance;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}

class SavingsAccount extends Account {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", Balance: " + balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", Balance: " + balance);
        } else {
            System.out.println("Insufficient funds! Withdrawal denied.");
        }
    }
}

class CurrentAccount extends Account {

    CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", Balance: " + balance);
    }

    @Override
    void withdraw(double amount) {
        balance -= amount; 
        System.out.println("Withdrawn: " + amount + ", Balance: " + balance);
    }
}

public class BankTest {
    public static void main(String[] args) {
        Account savings = new SavingsAccount(1000);
        Account current = new CurrentAccount(1000);

        savings.deposit(500);
        savings.withdraw(2000); 

        current.deposit(500);
        current.withdraw(2000); 
    }
}