
public class ShapeAreaCalc {
   public static void main(String[] args) {

    //one reference many objects with different answers - runtime polymorphism 
       Shape s ;

       s = new Circle(5);
       System.out.println(s.calcArea());

       s = new Rectangle(5, 10);
       System.out.println(s.calcArea());

       s = new Triangle(5, 10);
       System.out.println(s.calcArea());
   } 
}

class Shape{

    // same name diff parameter in same class - compile time polymorphism
    double calcArea(){
        return 0;
    }
}

class Circle extends Shape{
    double r;
    Circle(double r){  
        this.r = r;
    }

    @Override 
    double calcArea(){
        return Math.PI*r*r;
    }
}

class Rectangle extends Shape{
   double l, b;
    Rectangle(double l, double b){  
        this.l = l;
        this.b =b;
    }
    
    @Override 
    double calcArea(){
        return l*b;
    }
}

class Triangle extends Shape{
   double h, b;
    Triangle(double h, double b){  
        this.h = h;
        this.b =b;
    }
    
    @Override 
    double calcArea(){
        return 0.5*h*b;
    }
}