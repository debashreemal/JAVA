public class StaticInstanceVar{
    static String college = "saraswati"; //static variable is shared by all objects of the class
    String student; //instance variable is unique to each object of the class

    StaticInstanceVar(String student){
        this.student = student;
    }

    void show() {
        System.out.println(" Student: " + student + " studies at College: " + college);
    }

    public static void main(String[] args) {
        //2 objects has own copy
        StaticInstanceVar a = new StaticInstanceVar("Ramesh");
        StaticInstanceVar b = new StaticInstanceVar("Suresh");

        System.out.println("Before change: ");
        a.show();
        b.show();

        StaticInstanceVar.college = "The Tech Academy"; //change in static variable will reflect in all objects
        System.out.println("After change: ");
        a.show();
        b.show();

        b.student = "Debss"; //change in instance variable will not reflect in other objects
        System.out.println("After change: ");
        a.show();
        b.show();
    }
}

//shared - static ( one copy shared by all objects )
//indivisual - instance ( each object has its own copy )
