public class HospitalManagement {
    public static void main(String[] args) {

        Doctor a = new Doctor("Debss", 50, "Clinical", 200);
        System.out.println("Doctor");
        a.display();

        Patient a1 = new Patient("Riya", 70, "Fever", "Debss");
        System.out.println("Patient");
        a1.display();
    }
}

class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor extends Person{
    String specialization ;
    int fee;

    Doctor(String name, int age, String specialization, int fee){
        super(name, age);
        this.specialization = specialization;
        this.fee = fee;
    }

    @Override 
    void display(){
        super.display();
        System.out.println("Doctors Specialization: " + specialization);
        System.out.println("Consulatation Fee: " + fee);
    }
}

class Patient extends Person{
    String disease ;
    String doctorAss;

    Patient(String name, int age, String disease, String doctorAss){
        super(name, age);
        this.disease = disease;
        this.doctorAss = doctorAss;
    }

    @Override
    void display(){
        super.display();
        System.out.println("Patient Disease: " + disease);
        System.out.println("Assigned Doctor: " + doctorAss);
    }
}