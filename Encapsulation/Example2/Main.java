package OOPS.Encapsulation.Example2;

class car{
    private String brand;
    private int Speed;

    public car(String brand, int Speed){
        this.brand = brand;
        setSpeed(Speed);
    } 

    public String getBrand(){
        return brand;
    }

    public int getSpeed(){
        return Speed;
    }

    public void setSpeed(int Speed){
        if(Speed >= 0){
            this.Speed = Speed;
        }
        else{
            System.out.println("Speed cannot be negative.");
        }
    }

}
public class Main {
    public static void main(String[] args){
        car myCar = new car("Toyota", 120);
        System.out.println("Car Brand: "+ myCar.getBrand());
        System.out.println("Car Speed: "+ myCar.getSpeed() + "Km/h");
        myCar.setSpeed(-150);
        
    }
}
