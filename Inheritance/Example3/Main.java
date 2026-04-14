package OOPS.Inheritance.Example3;

class Person {
    String name;

    public Person(String name){
        this.name = name;
    }
}
class Student extends Person {
    int marks;

    public Student(String name, int marks){
        super(name);
        this.marks = marks;
    }
    public void displayInfo(){
        System.out.println(name + " scored " + marks);
    }

}
public class Main {
    public static void main(String[] args){
        Student student = new Student("Alice" , 85);
        student.displayInfo();
    }
}
