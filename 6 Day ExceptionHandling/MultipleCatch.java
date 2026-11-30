
public class MultipleCatch {
    public static void main(String[] args) {
        try{
            int r = 10/0;
            System.out.println(r);

            int [] val = {10, 20};
            System.out.println(val[7]);

        }catch(ArithmeticException e){
            System.out.println("Invalid Arithmetic");
            System.out.println(e);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Array index");
        }catch(Exception e){
            System.out.println("Other Problem Occured"); //global Exception -> when we dont know which excpetion will occur
        }
    }
}
