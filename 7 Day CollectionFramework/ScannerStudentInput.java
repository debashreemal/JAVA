import java.util.Scanner;

public class ScannerStudentInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Rollno: ");
        int roll = sc.nextInt();

        System.out.print("Enter Marks: ");
        double mark = sc.nextDouble();

        System.out.println("Name: " + name);
        System.out.println("Age: " + roll);
        System.out.println("Marks: " + mark);

        sc.close();
    }
}

