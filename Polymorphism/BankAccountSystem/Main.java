package OOPS.Polymorphism.BankAccountSystem;

class BankAccount {
    protected double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposite(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid value");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount < balance) {
            balance -= amount;
        } else {
            System.out.println("Limit exceeded");
        }
    }

    void show() {
        System.out.println("Balance :" + balance);
    }
}

class CurrentAccount extends BankAccount {
    public CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance + 500) {
            balance -= amount;
        } else {
            System.out.println("Invalid amount");
        }
    }

}

public class Main {
    public static void main(String[] args) {
        BankAccount ba;
        ba = new CurrentAccount(5000);
        ba.withdraw(400);
        ba.show();
    }
}
