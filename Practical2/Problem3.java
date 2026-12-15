package Practical2;
import java.util.Scanner;

public class Problem3 {
   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String[] subjects = {"Java", "DB", "Python", "SE", "AIML", "IT"};
        int[] marks = new int[5];

        System.out.print("Student Name: ");
        String name = sc.nextLine();
        while(name.trim().isEmpty()){
            System.out.print("Student name Cannot be Blank. Enter again: ");
            name = sc.nextLine();
        } 

        for( int i = 0; i < 5; i++ ){
            marks[i] = -1;
            while( marks[i] < 0 || marks[i] > 100 ){
                System.out.println(subjects[i]);
                if(sc.hasNextInt()){
                    marks[i] = sc.nextInt();
                }
                else{
                    sc.next();
                }
            }
        }
        
        int h = high(marks);
        int l = low(marks);
        System.out.println("Name: " + name);
        System.out.println("Total: " + total(marks));
        System.out.println("Average: " + avg(marks));
        System.out.println("Status: " + (isPass(marks) ? "PASS" : "FAIL"));
        System.out.println("Grade: " + grade(marks));
        System.out.println("Highest: " + subjects[h] + " " + marks[h]);
        System.out.println("Lowest: " + subjects[l] + " " + marks[l]);

   }
  
    static int total(int[] marks){
        int sum = 0;
        for(int i = 0; i < marks.length; i++){
            sum = sum + marks[i];
        }
        return sum;
    }

    static double avg(int[] marks){
        return total(marks)/5.0;
    }

    static boolean isPass(int[] marks){
        for(int i = 0; i < marks.length; i++){
            if(marks[i] < 35){
                return false;
            }
        }
        return true;
    }

    static String grade(int[] marks){
        if(!isPass(marks)) return "Fail";
        if(avg(marks) >= 85) return "A";
        if(avg(marks) >= 70) return "B";
        if(avg(marks) >= 55) return "C";
        return "D";
    }

    static int high(int[] marks){
        int h = 0;
        for(int i = 1; i < marks.length; i++){
            if(marks[i] > marks[h]){
                h = i;
            }
        }
        return h;
    }

    static int low(int[] marks){
        int l = 0;
        for(int i = 1; i < marks.length; i++){
            if(marks[i] < marks[l]){
                l = i;
            }
        }
        return l;
    }
}
