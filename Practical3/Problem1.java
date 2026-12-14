import java.util.Scanner;

public class Problem1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        validation();
    }

    public static void validation(){
        
        int id;
        while(true){
            System.out.println("Enter Student ID: ");
            try {
                id = Integer.parseInt(sc.nextLine());
                if(id <= 0){
                   System.out.println("Id must be greater than zero");
                }
                else{
                    break;
                }
            }catch(NumberFormatException e){
                   System.out.println("enter a valid number");
            }
        }

        String name;
        while(true){
            System.out.println("Enter Student Name: ");
            name = sc.nextLine().trim();
            while(!name.isEmpty()){
                System.out.println("name cananot be empty. Enter Again: ");
                name = sc.nextLine().trim();
            }
            break;
        }

        double fee;
        while(true){
            System.out.println("Enter Course Fee: ");
            fee = sc.nextDouble();
            try{
                if(fee < 0){
                    throw new InvalidPaymentException("course fee less than 0 is not valid");
                }
                break;
            }catch(InvalidPaymentException e){
                System.out.print("write a valid input interger");
            }
        }

        double paid;
        while(true){
            System.out.println("Enter Amount Paid: ");
            paid = sc.nextDouble();
            try{
                if(paid > fee){
                    throw new InvalidPaymentException("payment should be less than course fee");
                }
                break;
            }catch(NumberFormatException e){
                System.out.println("enter a valid input");
            }
            catch(InvalidPaymentException e){
                System.out.println("enter positive number:");
            }
        }
        display(id, name, fee, paid);
        checkpayrules(paid, fee);
    }

    public static void checkpayrules(Double paid, Double fee){
        
        double remainFee = fee - paid ;

        if (remainFee == 0){
            System.out.println("fees paid");
        }
        else if (remainFee < paid){
            System.out.println("partially paid");
            System.out.println("Remaining fee: " + remainFee);
        }
        else{
            System.out.println("fee not paid");
        }
    }

    public static void display(Integer id, String name, Double fee, Double paid){
        System.out.println("printing your bill......");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Course Fee: " + fee);
        System.out.println("Amount Paid: " + paid);
    }
}


class InvalidPaymentException extends Exception{
        public InvalidPaymentException(String mesg){
            super(mesg);
        }
}