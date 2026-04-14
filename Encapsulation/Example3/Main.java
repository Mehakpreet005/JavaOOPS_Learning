package OOPS.Encapsulation.Example3;

class BankAccount {
    private double balance;
    private String lastTransaction;


    public BankAccount(double balance){
        if(balance >= 0){
            this.balance = balance;
        }
        else{
            System.out.println("Invalid initial balance. Setting to 0.");
            this.balance = 0;
        }
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            lastTransaction = "+" + amount;
        }
        else{
            System.out.println("Invalid amount.");
        }
    }
    
    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            lastTransaction = "-" + amount;
        }
        else{
            System.out.println("Invalid amount or insufficient balance.");
        }
    }
    
    public double getBalance(){
        return balance;
    }

    public void printSummary(){
        System.out.println("Last Transaction: "+ lastTransaction);
        System.out.println("Current Balance: "+ balance);
    }

}
public class Main{
    public static void main(String[] args){
        BankAccount myAccount = new BankAccount(1000);
        myAccount.deposit(1000);
        myAccount.withdraw(500);
        
        myAccount.printSummary();

    }


}
