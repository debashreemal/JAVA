import java.util.Scanner;

public class Problem1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try{
            validation();
        }catch (Exception e){
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }

    public static void validation(){
        
        int id;
        while(true){
            System.out.println("Enter Student ID: ");
            try {
                id = Integer.parseInt(sc.nextLine().trim());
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
            if(name.isEmpty()){
                System.out.println("name cananot be empty. Enter Again: ");
            }
            else{
                break;
            }
        }

        double fee;
        while(true){
            System.out.println("Enter Course Fee: ");
            try{
                fee = Double.parseDouble(sc.nextLine().trim());
                if(fee <= 0){
                    throw new InvalidPaymentException("course Fee must be greater than zero");
                }
                break;
            }catch(NumberFormatException e){
                System.out.print("write a valid number");
            }catch(InvalidPaymentException e){
                System.out.println(e.getMessage());
            }
        }

        double paid;
        while(true){
            System.out.println("Enter Amount Paid: ");
            try{
                paid = Double.parseDouble(sc.nextLine().trim());

                if (paid <= 0) {
                    throw new InvalidPaymentException("Payment must be greater than zero");
                }
                if(paid > fee){
                    throw new InvalidPaymentException("payment must be less than course fee");
                }
                break;
            }catch(NumberFormatException e){
                System.out.println("enter a valid input");
            }
            catch(InvalidPaymentException e){
                System.out.println(e.getMessage());
            }
        }
        checkpayrules(id, name, fee, paid);
    }

    public static void checkpayrules(int id, String name, Double fee, Double paid){
        double remainFee = fee - paid ;
        String status;

        if (remainFee == 0){
            status = "Paid";
        }
        else if (remainFee < fee){
            status = "Partially Paid";
        }
        else{
            status = "Pending";
        }
        display(id, name, fee, paid, remainFee, status);
    }

    public static void display(Integer id, String name, Double fee, Double paid, Double remainFee, String status){
        System.out.println("......printing your bill......");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Course Fee: " + fee);
        System.out.println("Amount Paid: " + paid);
        System.out.println("Amount Remaining: " + remainFee);
        System.out.println("Amount Status: " + status);
        System.out.println("See You Tommorow..... ");
    }
}


class InvalidPaymentException extends Exception{
        public InvalidPaymentException(String mesg){
            super(mesg);
        }
}