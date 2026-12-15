package Practical2_OOP;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Problem6 {
    static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {  

        ArrayList<Student> slist = new ArrayList<>();
        HashSet<String> emailSet = new HashSet<>();
        HashMap<Integer, Student> idMap = new HashMap<>();

        Boolean run = true;
        while(run){
            
            System.out.println("Select a Menu Option ");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Total Student Count");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    
                    if(idMap.containsKey(id)){
                        System.out.println("Enter Unique Student Id" + id + "already exists");
                        break;
                    }
                    System.out.println("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.println("Enter Email: ");
                    String email = sc.nextLine();

                    if(emailSet.contains(email.toLowerCase())){
                        System.out.println("Enter unique Email Id" + email + "already exists");
                        break;
                    }

                    System.out.println("Enter Course: ");
                    String course = sc.nextLine();

                    Student obj = new Student(id, name, email, course);

                    slist.add(obj);
                    emailSet.add(email.toLowerCase());
                    idMap.put(id, obj);

                    System.out.println("Student added Successfully.");
                    break;

                case 2:
                    if (slist.isEmpty()){
                        System.out.println("Student list is Empty.");
                    }
                    else {
                        System.out.println("Listing Students: ");
                        for( Student s : slist){
                        System.out.println(s);
                        }
                    }    
                    break;  
                    
                case 3:
                    System.out.println("Enter Student ID to Search");
                    int search = sc.nextInt();
                    Student found = idMap.get(search);

                    if(found != null){
                        System.out.println("Student Found: " + found);
                    }
                    else{
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    System.out.println("Total Student Count: " + slist.size());
                    break;

                case 5:
                    run = false;
                    System.out.println("Exiting.... ");
                    break;

                default:
                    System.out.println("Invalid Input");
                    break;
            }
        }
        sc.close();
    }    
} 

class Student{
    int id;
    String name;
    String email;
    String course;

    Student(int id, String name, String email, String course){
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public String toString(){
        return " Id: " + id + " Name: " + name + " Email: " + email + " Course: " + course;
    }
}