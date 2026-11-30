public class StudentMarksValidate {
    public static void main(String[] args) {
        Student obj = new Student();
        try{
            obj.marks(-50);
        }catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
    }
}

class InvalidMarksException extends Exception{
    InvalidMarksException(String message){
        super(message);
    }
}

class Student{
    void marks(int m) throws InvalidMarksException{
        if( m <= 0 || m >= 100 ){
            throw new InvalidMarksException("Marks should be in range 0 to 100");
        }
        System.out.println("Student Marks: " + m);
    }
}
