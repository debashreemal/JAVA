//  Equals operators == (Compares Memory Address) and .equals() (Compares Values/ text content)

public class Equals {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello"; //both points same memory address
        String str3 = new String("Hello"); //new created diff memory address

        System.out.println("Using == operator:");
        System.out.println("str1 == str2: " + (str1 == str2)); // true, same memory address
        System.out.println("str1 == str3: " + (str1 == str3)); // false, different memory address

        System.out.println("\nUsing .equals() method:");
        System.out.println("str1.equals(str2): " + str1.equals(str2)); // true, same content
        System.out.println("str1.equals(str3): " + str1.equals(str3)); // true, same content
    }
}