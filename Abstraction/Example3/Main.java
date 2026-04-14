package OOPS.Abstraction.Example3;

abstract class Employee{
        int bonus;
        int allowance;
        int baseSalary;
        

        public Employee(int bonus, int allowance){
            this.bonus = bonus;
            this.allowance = allowance;
        }

        abstract void calculateSalary();
}
class Developer extends Employee{
    public Developer(int bonus, int salary){
        super(bonus, 0);
        this.baseSalary = salary;
    }

    void calculateSalary(){
        System.out.println(bonus + baseSalary);
    }
}
class Manager extends Employee{
    public Manager(int allowance, int baseSalary){
        super(0, allowance);
        this.baseSalary = baseSalary;
    }

    void calculateSalary(){
        System.out.println(allowance + baseSalary);
    }
}
public class Main {
    public static void main(String[] args){
        Developer Mehak = new Developer(5000, 50000);
        Mehak.calculateSalary();

        Manager Raninder = new Manager(10000, 100000);
        Raninder.calculateSalary();
    }
}
