public class DivisonCalculator {
    public static void main(String[] args) {
        try{
            div(9, 10);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }

    static void div(double a, double b) throws ArithmeticException{
        if( b == 0 ){
            throw new ArithmeticException("Cannot divide by zero");
        }
        System.out.println("Division of a and b: " + a/b);
   }
}


