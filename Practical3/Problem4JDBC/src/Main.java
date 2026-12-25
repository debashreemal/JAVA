package Problem4JDBC.src;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);     // reads typing
    static StudentDAO dao = new StudentDAO();       // database work

    public static void main(String[] args) {
        while (true) {                              // menu repeats
            System.out.println("\n1.Add 2.List 3.Search 4.Update 5.Delete 6.Exit");
            System.out.println("Enter choice:");
            String choice = sc.nextLine().trim();
            if (choice.equals("6")) break;          // Exit

            try {
                switch (choice) {
                    case "1" -> {                   // Add
                        dao.addStudent(readStudent(0));
                        System.out.println("Student added");
                    }
                    case "2" -> {                   // List
                        for (Student s : dao.getAllStudents()) System.out.println(s);
                    }
                    case "3" -> {                   // Search
                        Student s = dao.findById(readNumber("Student ID"));
                        System.out.println(s == null ? "Student not found" : s);
                    }
                    case "4" -> {                   // Update
                        int id = readNumber("Student ID");
                        if (dao.findById(id) == null) {
                            System.out.println("Student not found");
                        } else {
                            dao.updateStudent(readStudent(id));
                            System.out.println("Updated");
                        }
                    }
                    case "5" -> {                   // Delete
                        int id = readNumber("Student ID");
                        System.out.println(dao.deleteStudent(id) ? "Deleted" : "Student not found");
                    }
                    default -> System.out.println("Choose 1 to 6");
                }
            } catch (SQLException e) {              // program keeps running
                switch (e.getErrorCode()) {         // MySQL error number
                    case 1062 -> System.out.println("Email already exists");
                    case 1452 -> System.out.println("Course ID does not exist");
                    case 1451 -> System.out.println("Cannot delete: student has payments");
                    default -> System.out.println("Database error: " + e.getMessage());
                }
            }
        }
    }

    // asks all details
    static Student readStudent(int id) {
        return new Student(id, readText("Name"), readText("Email"), readText("Phone"),
                readAge(), readNumber("Course ID"));
    }

    // age from 1 to 100
    static int readAge() {
        while (true) {
            int age = readNumber("Age");
            if (age <= 100) return age;
            System.out.println("Age must be 1 to 100");
        }
    }

    // no blank input
    static String readText(String label) {
        while (true) {
            System.out.println("Enter " + label + ":");
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println(label + " cannot be blank");
        }
    }

    
    // only numbers above 0
    static int readNumber(String label) {
        while (true) {
            try {
                int value = Integer.parseInt(readText(label));
                if (value > 0) return value;
                System.out.println("Must be above 0");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number");
            }
        }
    }
}