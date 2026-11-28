
public class EmployeeMultilevel {
    public static void main(String[] args) {
        Manager obj = new Manager("Debashree", "D101", 1000000, "Computer");
        obj.display();
    }
}

class Person{
    String name;

    Person(String name){
        this.name = name;
    }

    void display(){
        System.out.println("Name: " + name);
    }
}

class Employee extends Person{
    String eid;
    int salary;

    Employee(String name, String eid, int salary){
        super(name);
        this.eid = eid;
        this.salary = salary;
    }

    @Override   
    void display(){
        super.display();
        System.out.println("Employee ID: " + eid);
        System.out.println("Employee Salary: " + salary);
    }
}

class Manager extends Employee{
    String branch;

    Manager(String name, String eid, int salary, String branch){
        super(name, eid, salary);
        this.branch = branch;
    } 

    @Override
    void display(){
        super.display();
        System.out.println("Employee Branch: " + branch);
    }
}
