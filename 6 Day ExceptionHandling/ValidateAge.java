
public class ValidateAge {
    
    public static void main(String[] args) {
        try{
            verify(8);
        }catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }    
    }

    //Static used when calling methods without creating an object within the class   
    static void verify(int age) throws InvalidAgeException{
        if(age < 18){
            throw new InvalidAgeException("Minimum age is 18");
        }
        System.out.println("Eligible");
    }
}

class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}