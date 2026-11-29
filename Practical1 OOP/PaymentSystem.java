public class PaymentSystem {
    public static void main(String[] args) {

       Creditcard p = new Creditcard(600);
       p.pay();   

    }
}

class Payment{
    int a;
    Payment(int a){
        this.a = a;
    }

    void pay(){

    }
}

class Creditcard extends Payment{
    Creditcard(int a){
        super(a);
    }

    void pay(){
        System.out.println("CreditCard Payment Rs: " + a);
    }
}

class UPI extends Payment{
    UPI(int a){
        super(a);
    }

    void pay(){
        System.out.println("UPI Payment Rs: " + a);
    }
}

class Cash extends Payment{
    Cash(int a){
        super(a);
    }

    void pay(int a){
        System.out.println("Cash Payment Rs: " + a);
    }
}
