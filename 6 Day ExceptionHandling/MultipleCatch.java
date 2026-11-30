
public class MultipleCatch {
    public static void main(String[] args) {
        try{
            int [] val = {10, 20};
            System.out.println(val[7]);
            int r = 10/0;
            System.out.println(r);

        }catch(ArithmeticException e){
            System.out.println("Invalid Arithmetic");
            System.out.println(e);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Array index");
            System.out.println(e);
        }catch(Exception e){
            System.out.println("Other Problem Occured");
            System.out.println(e);//global Exception -> when we dont know which excpetion will occur
        }
    }
}
