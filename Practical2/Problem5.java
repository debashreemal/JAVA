package Practical2;
public class Problem5 {
    public static void main(String[] args) {
       Student s = new Student("Debss", "deb@gmail.com", "9875626738", 101, "Java"); 
       Teacher t = new Teacher("priya", "priya@gmail.com", "9879865738l", 201, "SpringBoot"); 
       s.display();
       t.display();
    }
}

class Person{

    private String name;
    private String email;
    private String mobileno;

    Person(String name, String email, String mobileno){
        if( name.isEmpty()){
            throw new IllegalArgumentException("Name Cannot be Blank");
        }
        if(email.isEmpty()){
            throw new IllegalArgumentException("Email Cannot be Blank");
        }

        this.name = name;
        this.email = email;
        this.mobileno = mobileno;
    }

    public String getname(){
        return name;
    }

    void display(){        
        System.out.println("Student Name: " + getname());
        System.out.println("Student Email: "+ email);
        System.out.println("Student Mobile no: " + mobileno);
    }
}

class Student extends Person{
    int sid;
    String scourse;

    Student(String name, String email, String mobileno, int sid, String scourse){
        super(name, email, mobileno);
        this.sid = sid;
        this.scourse = scourse;
    }

    @Override
    void display(){
        super.display();
        System.out.println("Student Id: " + sid);
        System.out.println("Student Course: " + scourse);
    }
}

class Teacher extends Person{
    int tid;
    String specialization;

    Teacher(String name, String email, String mobileno, int tid, String specialization){
        super(name, email, mobileno);
        this.tid = tid;
        this.specialization = specialization;
    }

    @Override
    void display(){
        super.display();
        System.out.println("Teacher Id: " + tid);
        System.out.println("Teacher specialization: " + specialization);
    }
}