import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountCollectors {

    public static void main(String[] args) {

        List<String> city = Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Delhi", "Kolkata", "Mumbai", "Noida", "Pune");

        long count = city.stream()
                .filter(w -> w.length() > 6)
                .collect(Collectors.counting());

        System.out.println(count);

    }
}
