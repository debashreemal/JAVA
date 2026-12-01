import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorArrayList {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Debs");
        names.add("Meera");
        names.add("Meera");

        Iterator<String> iterator = names.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
