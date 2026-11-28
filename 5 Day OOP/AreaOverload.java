
public class AreaOverload {
    public static void main(String[] args) {

        Area obj = new Area();
        System.out.println("Square: " + obj.area(3));
        System.out.println("Circle: " + obj.area(9));
        System.out.println("Rectangle: " + obj.area(3, 8));
    }
}

class Area{

    double area(int s){
        return s*s;
    }

    double area(double r){
        return 3.14*r*r;
    }

    double area(double l, double b){
        return l*b;
    }
}
