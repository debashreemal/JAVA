//Imagine to calculate sum of integers without knowing the exact number of integers to be summed. 

public class VarargsSum{
    public static void main(String[] args){
        System.out.println("Sum of 1, 2, 3 is: " + sum(1, 2, 3));
        System.out.println("Sum of 10, 20 is: " + sum(10, 20));
        System.out.println("Sum of 5, 15, 25, 35 is: " + sum(5, 15, 25, 35));
    }

    // int... means any number of ints stored in form of array
    static int sum(int... nums) {
        int total = 0;
        for(int n : nums) {
            total += n;
        }
        return total;
    }
}
