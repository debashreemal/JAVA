
public class EmployeeSalaryCalc {
    public static void main(String[] args) {

        Employee obj1 = new Employee();
        Employee obj = new Employee("e10", "Debashree", 10000);
        
        obj.calcsalary();
        obj.display();
        obj.calcsalary(100);
        obj.display();
    }
}

class Employee{
    String eid = "e20";
    String ename = "Deb";
    int salary = 100;

    Employee(){
       System.out.println("Default Employee: " + eid + " " + ename + " " + salary);
    }

    Employee(String eid, String ename, int salary){
        this.eid = eid;
        this.ename = ename;
        this.salary = salary;
    }

    //Method Overloading 
    int calcsalary(){
        return salary;
    }

    int calcsalary(int bonus){
        return salary += bonus;
    }

    void display(){
        System.out.println("Employee Id: " + eid);
        System.out.println("Employee Name: " + ename);
        System.out.println("Employee Salary: " + salary);
    }

}
