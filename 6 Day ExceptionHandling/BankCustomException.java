public class BankCustomException {
    public static void main(String[] args) {
        Bank a = new Bank();
        try{
            a.withdraw(7000);
        }catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}

class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String message){
        super(message);
    }
}

class Bank{
    private double bal = 500;

    public void withdraw(double amount) throws InsufficientBalanceException{
            if(amount <= 0){
                throw new IllegalArgumentException("Amount must be greater than zero");
            }
            if(amount > bal){
                throw new InsufficientBalanceException("Insufficient Balance Available: " + bal);
            }
            bal -= amount;
            System.out.println("Withdrawal Successfull: " + bal);
    }
}


