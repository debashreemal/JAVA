//Enum is Fixed List of Allowed Values/Constraints nobody can change

public class EnumOrderStatus {

    //fixed list of constraints in CAPS for OrderStatus
    enum OrderStatus{
        PLACED, PACKED, SHIPPED, DELIVERED, CANCELLED
    }

    public static void main(String[] args) {
        System.out.println("All Order Status");

        for(OrderStatus i : OrderStatus.values()){ //Gives all enum constraints
            System.out.println(i.ordinal() + " : " + i); //ordinal gives index of enum 
        }

        OrderStatus current = OrderStatus.SHIPPED; //assigning enum value to variable
        System.out.println("Current Status: " + current);

        if(current == OrderStatus.SHIPPED){ //comparing enum value with enum constraint
            System.out.println("Order is on the way!");
        }

    }

}
