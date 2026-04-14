package OOPS.Inheritance.Example2;

class Animal {
    public void eat(){
        System.out.println("Animals eat foods.");
    }
}
class Dog extends Animal{
    public void bark(){
        System.out.println("Dogs bark.");
    }
}
public class Main {
    public static void main(String[] args){
        Dog dog = new Dog();
        dog.eat();
        dog.bark();
    }
}
