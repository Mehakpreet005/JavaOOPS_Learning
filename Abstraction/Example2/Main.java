package OOPS.Abstraction.Example2;

interface vehicle{
    void start();
}

class Car implements vehicle {
    public void start(){
        System.out.println("Car started");
    }
}
public class Main {
    public static void main(String[] args){
        vehicle car = new Car();
        car.start();
    }
}
