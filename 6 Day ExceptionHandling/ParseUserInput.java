
public class ParseUserInput {
    public static void main(String[] args) {
        String i = "12A";
        try{
            int n = Integer.parseInt(i);
            System.out.println(i);
        }catch(NumberFormatException e){
            System.out.println("Please provide digits only.");
        }finally{
            System.out.println("Input Processing Finished");
        }
    }
}
