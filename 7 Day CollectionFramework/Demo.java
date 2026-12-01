
public class Demo {
    public static void main(String[] args) {
        System.out.println("Main starts");
        new Demo();
    }

    static{
        System.out.println("1. Static Block");
    }
    
    { 
        System.out.println("1. Instance Block");
    }

}
