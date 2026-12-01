import java.util.List;
import java.util.stream.Collectors;

public class StudentCollectDemo {
    public static void main(String[] args) {
        List<String> names = List.of("Asha", "Debss", "pihuu", "Alice");

            List<String> namesStartingWithA = names.stream()
                .filter( name -> name.startsWith("A"))
                .sorted()
                .collect(Collectors.toList());
            System.out.println(namesStartingWithA);
    }
}