
//Create method that accept number and throw IllegalArguementExecption if Number is 0 or -ve

public class PositiveNumberValidate {
    public static void main(String[] args) {
        try{
            check(0);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    static void check(int n){
        if ( n <= 0 ){
            throw new IllegalArgumentException("Number Has to be Positive");
        }
        System.out.println("Valid Number: " + n);
    }
}
