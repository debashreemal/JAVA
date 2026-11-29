
public class BankManagement {
    public static void main(String[] args) {
        BankAccount user = new BankAccount(95467290, "Debss", 999);
        user.display();
        user.deposit(-100);
        user.withdraw(10000);
        System.out.println("After Balance: " + user.bal());
    }
}

class BankAccount{
    private int accountno;
    private String holdername;
    private double balance;

    BankAccount(int accountno, String holdername, double balance){
        this.accountno = accountno;
        this.holdername = holdername;
        this.balance = balance;
    }

    void deposit(int amount){
        if(amount > 0){
            balance += amount;
        }
        else{
            System.out.println("Non positive transactions are not allowed");
        }
    }

    void withdraw(int amount){
        if(amount <= balance){
            balance -= amount;
        }
        else{
            System.out.println("Insufficient Bank Balance");
        }
    }

    double bal(){
        return balance;
    }

    void display(){
        System.out.println("Account Number: " + accountno);
        System.out.println("Holder Name: " + holdername);
        System.out.println("Current Balance: " + balance);
    }
}