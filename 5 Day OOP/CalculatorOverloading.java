
public class CalculatorOverloading {
    public static void main(String[] args) {       
        Calculator cal = new Calculator();

        cal.add();
        System.out.println(cal.add(1, 3));
        System.out.println(cal.add(1, 3, 4));
        System.out.println(cal.add(3.4, 3.8));
    }
}

class Calculator{

    void add(){
        System.out.println("Blank");
    }

    int add(int a, int b){
        return a+b;
    }

    int add(int a, int b, int c){
        return a+b+c;
    }

    double add(double a, double b){
        return a+b;
    }

}