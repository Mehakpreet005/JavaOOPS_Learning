package OOPS.Polymorphism.CompileTime.Example1;

class MathUtil{
    int add(int a, int b){
        return a + b;
    }

    int add(int a, int b, int c){
        return a + b + c;
    }
}
public class Main{
    public static void main(String[] args){
        MathUtil mathUtil = new MathUtil();
        System.out.println(mathUtil.add(5, 10));
        System.out.println(mathUtil.add(5,5,5));

    }
}