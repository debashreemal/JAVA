import java.util.Scanner;

public class ValidateRollMarks {
    public static void main(String[] args){

        int rollno = valroll("Enter roll number: ");
        int marks = valmarks("Enter marks: ");

        System.out.println("Roll number: " + rollno);
        System.out.println("Marks: " + marks);
    }

    static final Scanner sc = new Scanner(System.in);

    static int valroll(String message){
        while(true){

            System.out.print(message);
            String input = sc.nextLine().trim();

            try{
                int roll = Integer.parseInt(input);

                if(roll > 0){
                    return roll;
                }
                System.out.println("Roll number must be greater than 0");                
            }catch(NumberFormatException e){
                System.out.println("Please enter a valid integer.");
            }
        }

    }

    static int valmarks(String message){
        while(true){
            System.out.print(message);
            String input = sc.nextLine().trim();

           try{
               int marks = Integer.parseInt(input);

               if(marks >= 0 && marks <= 100){
                    return marks;
               }
               System.out.println("Marks must be between 0 and 100");
           }catch(NumberFormatException e){
                System.out.println("Please enter a valid integer.");
            
           }
        }
    }
}


