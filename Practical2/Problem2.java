package Practical2;
import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Trainer Name: ");
        String name = sc.nextLine();

        System.out.println("Base Salary: ");
        double basesal = sc.nextDouble();
        while ( basesal <= 0 ) {
            System.out.println("Base salary has to be greater than 0.");
            System.out.println("Enter Base salary again.");
            basesal = sc.nextDouble();
        }
        
        
        System.out.println("Working Days: ");
        Double workday = sc.nextDouble();
        while( workday < 1 || workday > 31){
            System.out.println("Working Days must be in between 1-31");
            System.out.println("Enter Working Days again.");
            workday = sc.nextDouble();
        }

        System.out.println("Days Present: ");
        int present = sc.nextInt();
        System.out.println("Approved Paid Leaves: ");
        int leave = sc.nextInt();

        while( present < 0 || leave < 0 || present + leave > workday){
            System.out.println("Invalid values. Enter again:");
            System.out.println("Days Present: ");
            present = sc.nextInt();
            System.out.println("Approved Paid Leaves: ");
            leave = sc.nextInt();
        }
        
        int paydays = present + leave;
        double dailyrate = basesal / workday;
        double grosspay = dailyrate * paydays;

        double penalty = 0;      
        if(paydays < (0.75*workday)){
            penalty = basesal * 0.02;
        }
        
        double finalpay = grosspay - penalty;
        if(finalpay < 0){
            finalpay = 0;
        }
        
        
        System.out.println("Trainer Monthly Salary Processor:");
        System.out.println("Trainer name: " + name);
        System.out.println("Daily Rate: " + dailyrate);
        System.out.println("Payable Days: " + paydays);
        System.out.println("Attendance % : " + ((present*100)/workday) + "%");
        System.out.println("Gross Payable: " + grosspay);
        System.out.println("Penalty: " + penalty);
        System.out.println("Final Payable: " + finalpay);        
    }    
}
