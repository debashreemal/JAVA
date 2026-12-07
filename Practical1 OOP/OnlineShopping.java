import java.util.ArrayList;

public class OnlineShopping {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Laptop", 800.00);
        Product p2 = new Product(2, "Smartphone", 500.00);
        Product p3 = new Product(3, "Headphones", 150.00);

        Cart c = new Cart();
        c.add(p1);
        c.add(p2);
        c.add(p3);

        c.display();
        
        System.out.println("Total Price: Rs " + c.totalPrice());
    }
}

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class Cart {
    ArrayList<Product> prod = new ArrayList<>();

    void add(Product p) {
        prod.add(p);
    }

    void display() {
        System.out.println("Products in Cart:");
        for (Product p: prod) {
            System.out.println("ID: " + p.id + ", Name: " + p.name + ", Price: Rs " + p.price);
        }
    }

    double totalPrice() {
        double t = 0;
        for (Product p: prod) {
            t += p.price;
        }
        return t;
    }
}
