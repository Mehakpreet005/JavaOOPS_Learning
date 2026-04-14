package OOPS.Encapsulation.Example1;

class BankAccount{
    private double balance;

    public void deposite(double amount){

        if(amount>0){
            balance += amount;

        }

    }
    public double getBalance(){
        return balance;
    }
}
public class Main {
    
    public static void main(String[] args){
        BankAccount acc = new BankAccount();
        acc.deposite(100.50);
        System.out.println("Current Balance: " + acc.getBalance());

    }
}
