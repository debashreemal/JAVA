
public class StudentManagement {
    public static void main(String[] args) {
        
        Student s1 = new Student();
        s1.setdetail(26, "Debashree", 80, 90, 100);

        Student s2 = new Student();
        s2.setdetail(71, "Pikuu", 99, 100, 96);
        
        s1.display();
        s2.display();
    }
}

class Student{
    int rollno;
    String name;
    int m1, m2, m3;

    void setdetail(int rollno, String name, int m1, int m2, int m3){
        this.rollno = rollno;
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    int total(){
        return m1 + m2 + m3;
    }

    int percentage(){
        return (total()*100) / 300;
    }

    void display(){
        System.out.println("Student Rollno: " + rollno);
        System.out.println("Student Name: " + name);
        System.out.println("Student Total Marks: " + total());
        System.out.println("Student Percentage: " + percentage());
    }
}