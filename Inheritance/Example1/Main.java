package OOPS.Inheritance.Example1;

 class BankAccount {
    protected double balance;

    public BankAccount(double balance ){
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount>0){
            balance += amount;
        }
    }

    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance -= amount;
        }
    }
    public void showBalance(){
        System.out.println("Current balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    public SavingsAccount(double balance){
        super(balance);
    }

    public void addInterest(){
        balance += balance * 0.05;
    }
}
class CurrentAccount extends BankAccount{
    public CurrentAccount(double balance){
        super(balance);
    }

    public void withdraw(double amount){
        if(amount>0 && amount<= balance + 500){
            balance -= amount;
        }
        else{
            System.out.println("Limit exceeded.");
        }
    }
}
public class Main{
    public static void main(String[] args){
        SavingsAccount savings = new SavingsAccount(1000);
        savings.addInterest();
        savings.showBalance();


        CurrentAccount current = new CurrentAccount(1000);
        current.withdraw(1300);
        current.showBalance();
    }
}