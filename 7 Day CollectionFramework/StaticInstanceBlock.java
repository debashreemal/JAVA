public class StaticInstanceBlock {

    public static void main(String[] args) {
        
        System.out.println("Main method is invoked");
        System.out.println(StaticInstanceBlock.Deb);
        
        System.out.println("Creating first object"); //instance block is invoked before constructor is invoked
        new StaticInstanceBlock();

        System.out.println("Creating second object"); 
        new StaticInstanceBlock();
    }

    static String Deb;

    //runs once when class loading and before main method is invoked
    static {      
        Deb = "The is Debss World!  "; //static block is used to initialize static variable
        System.out.println("1. Static block is invoked"); 
    }

    //Instance block runs every time when object is created and before constructor is invoked
    {
        System.out.println("2. Instance block is invoked");
    }

    StaticInstanceBlock(){
        
        System.out.println("3. Constructor is invoked");
    }

}
