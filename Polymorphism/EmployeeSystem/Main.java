package OOPS.Polymorphism.EmployeeSystem;

class Employee{
    String name;
    double salary;

    public Employee(double salary){
        this.salary = salary;
    }
    
    void calculateSalary(double salary){
        System.out.println("Salary is" + salary);
    }

}

class Developer extends Employee{

    public Developer(double salary){
        super(salary);
    }
    @Override
    void calculateSalary(double bonus){
        salary = salary + bonus;
        System.out.println(salary);
    }
}

class Manager extends Employee{
    public Manager(double salary){
        super(salary);
    }
    @Override
    void calculateSalary(double allowance){
        salary = salary + allowance;
        System.out.println(salary);
    }

}
public class Main {
    public static void main(String[] args){
        Employee emp;

        emp = new Developer(5000000);
        emp.calculateSalary(10000);

        emp = new Manager(10000);
        emp.calculateSalary(300);
    }
}
