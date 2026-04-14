package OOPS.Abstraction.Example1;

abstract class Animal{
    abstract void sound(); //abstract method 


    void Sleep(){
        System.out.println("Sleeping...");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks..");
    }
}
public class Main {
        public static void main(String[] args){
            Dog d = new Dog();
            d.sound();
            d.Sleep();
        }
}
