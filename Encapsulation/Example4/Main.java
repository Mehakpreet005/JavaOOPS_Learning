package OOPS.Encapsulation.Example4;

class Student{
    private float marks = 100.0f;

    public void setMarks(float marks){
        if(marks>=0 && marks <= 100){
            this.marks = marks;
        }
        else{
            System.out.println("Invalid marks. Marks should be between 0 and 100.");
        }
    }
    public double getMarks(){
        return marks;
    }
}
public class Main {
    public static void main(String[] args){
        Student student = new Student();
        student.setMarks(75.5f);
        System.out.println("You scored: " + student.getMarks());
    }
}
