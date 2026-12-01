import java.util.ArrayList;
import java.util.List;

public class ListDemo{
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();
        names.add("Debs");
        names.add("Meera");  
        names.add("Piku");
        names.add("Piku");

        System.out.println(names);
        System.out.println("First: " + names.get(0));
        System.out.println("Sizet: " + names.size());

        names.set(1, "Priya");
        names.remove("Meera");
        System.out.println(names);
        System.out.println("Has Piku? " + names.contains("Piku"));
    }
}
