package OOPS.Polymorphism.PaymentSystem;

class Payment{
    void Pay(){
        System.out.println("transaction processing...");
    }
}
class UPI extends Payment{
    @Override
    void Pay(){
        System.out.println("Paying via UPI...");
    }
}
class Card extends Payment{
    @Override
    void Pay(){
        System.out.println("Paying via card...");
    }
}
public class Main {
    public static void main(String[] args){
        Payment p ;
        p = new UPI();
        p.Pay();

        p = new Card();
        p.Pay();
    }
}
