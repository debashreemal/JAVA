public class Finally {
    public static void main(String[] args) {
        try{
            System.out.println("Opening Operation");
            int a = 10/2;
            System.out.println(a);
        }catch(ArithmeticException e){
            System.out.println("Calculation Failed");
        }finally{
            System.out.println("Cleanip Setup");
        }
    }
}
