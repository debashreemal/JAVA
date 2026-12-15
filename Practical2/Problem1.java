package Practical2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine();         
        while ( name.trim().isEmpty()){
            System.out.println("Blank Name not allowed.");
            System.out.print("Enter your Name again: ");
            name = sc.nextLine();
        }          
        
        System.out.println("Enter your Category: ");
        System.out.println("Press 1: Student Rs 1,200 per seat");
        System.out.println("Press 2: Professional  Rs 2,000 per seat");
        int c;
        double ticket;
        String category;
        while(true){
            try{
                c = sc.nextInt();
                if( c == 1 || c == 2 ){
                    break;
                }
                else{
                   System.out.println("Enter a Number 1 or 2."); 
                }
            }catch(InputMismatchException e){
                System.out.println("Enter a valid Number.");
                sc.next();
            }
        }
        if( c == 1 ){
            ticket = 1200;
            category = "Student";
        }

        else{
            ticket = 2000;
            category = "Professional";
        }

        System.out.println("Enter your Seat Count: ");
        int seat = sc.nextInt(); 
        while( seat<1 || seat>20){
            System.out.println("Seats outside 1-20 are not allowed.");
            System.out.print("Enter your seat again: ");
            seat = sc.nextInt();    
        }
        double subtotal = ticket * seat;

        System.out.print("Early Bird (Y/N): ");
        String early = sc.next();
        double earlyticket = 0;
        if(early.equalsIgnoreCase("Y")){
            earlyticket = subtotal * 0.10;
        } 
        else{
            earlyticket = 0;
        }
        double afterearlyticket = subtotal - earlyticket;

        double groupticket;
        if( seat >= 5 ){
            groupticket = afterearlyticket * 0.05;
        }
        else{
            groupticket = 0;
        }
        double aftergroupticket = afterearlyticket - groupticket;    

        double gst = aftergroupticket * 0.18;
        double Totalticket = aftergroupticket + gst;

        System.out.println("Invoice of Workshop Registration:");
        System.out.println("Name: " + name.trim());
        System.out.println("Seat count: " + seat);
        System.out.println("Your Ticket: " + ticket);
        System.out.println("Your Ticket Subtotal: " + subtotal);
        System.out.println("Your Early Bird Ticket: " + afterearlyticket);
        System.out.println("Your Group Ticket: " + aftergroupticket);
        System.out.println("Your Taxable Amount: " + gst);
        System.out.println("Your Total Ticket: " + Totalticket);
    }
}
