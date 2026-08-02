import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Partition {

    public static void main(String[] args) {

        List<String> city = Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Delhi", "Kolkata", "Mumbai", "Noida", "Pune");

        Map<Boolean, List<String >> output = city.stream()
                .collect(Collectors.partitioningBy(c->c.length()>6));

        System.out.println(output);

    }
}
