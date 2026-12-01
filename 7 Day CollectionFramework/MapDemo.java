import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        Map<Integer, String> Students = new HashMap<>();

        Students.put(101, "Debs");
        Students.put(102, "Piyush");
        Students.put(103, "Asha");
        Students.put(103, "Dev");  //Replace Asha

        System.out.println(Students.get(101));
        System.out.println(Students.containsKey(109));
        System.out.println(Students.size());

        for(Map.Entry<Integer, String> entry: Students.entrySet()){
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

// Integer, String => Wrapper Classes of int and String
