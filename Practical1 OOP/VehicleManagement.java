
public class VehicleManagement {
    public static void main(String[] args) {
        Vehicle v1 = new Bike("Honda", 200, 300);
        Vehicle v2 = new Car("BMW", 900, 4);
        v1.display();
        v2.display();
    }
}

class Vehicle{
    String brand;
    int speed;

    Vehicle(String brand, int speed){
        this.brand = brand;
        this.speed = speed;
    }

    void display(){
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

class Car extends Vehicle{
    int seat;

    Car(String brand, int speed, int seat){
        super(brand, speed);
        this.seat = seat;
    }

    @Override 
    void display(){
        super.display();
        System.out.println("Car's Seat: " + seat);
    }
}

class Bike extends Vehicle{
    int engineCC;

    Bike(String brand, int speed, int engineCC){
        super(brand, speed);
        this.engineCC = engineCC;
    }

    @Override 
    void display(){
        super.display();
        System.out.println("Bike's EngineCC: " + engineCC);
    }
}
