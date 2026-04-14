package OOPS.Inheritance.Example4;

class shape{
    void draw(){
        System.out.println("Drawing a shape.");
    }
}
class Circle extends shape{
    @Override
    void draw(){
        System.out.println("Drawing a Circle.");
    }
}
class Rectangle extends shape{
    @Override
    void draw(){
        System.out.println("Drawing a Rectangle.");
    }
}
public class Main {
    public static void main(String[] args){
        Circle c = new Circle();
        c.draw();
        Rectangle r = new Rectangle();
        r.draw();
    }
}
