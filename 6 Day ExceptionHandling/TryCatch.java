
public class TryCatch {
    public static void main(String[] args) {
      
       try{
        int r = 10/0;
        System.out.println(r);
       }catch(ArithmeticException e){
          System.out.println("Cannot divide by Zero");
       }
       System.out.println("Program Continues");
    }
}
