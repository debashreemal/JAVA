public class ParseInt {
    public static void main(String[] args) {
        System.out.println(safeParse("123", 0));  //valid
        System.out.println(safeParse("  79  ", 0));  //valid
        System.out.println(safeParse("abc", 0));  //invalid
        System.out.println(safeParse("45.6", 0));  //invalid
        System.out.println(safeParse("", 0));  //invalid
    }

    static int safeParse(String text, int defaultValue) {
        try{
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + text + ". Returning default value: " + 30);
            return 30; // to return any default value you want to return
        }
    }
}
