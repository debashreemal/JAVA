
public class StaticKeyword {
    public static void main(String[] args) {
        
        Student.show();  //show method is accesed by class name as the show method is static
        Student a = new Student(101);
        Student b = new Student(102);
        a.rollno = 30;
        a.institute = "xyz";   //shares value to b also as institute is static 
        System.out.println("Roll No: " + a.rollno);
        System.out.println("Roll No: " + b.rollno);
        System.out.println(a.institute);
        System.out.println(b.institute);
    }
}

class Student{
    static String institute = "The Tech Academy";
    int rollno;

    Student(int rollno){
        this.rollno = rollno; 
    }

    static void show(){
        System.out.println(institute);
    }
}

//this belongs to current class object 
//static belongs to current class  