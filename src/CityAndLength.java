import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CityAndLength {
    public static void main(String[] args) {

        List<String> cities = Arrays.asList("Bangalore","Chennai","Bagalkot", "Ballari","Belagavi", "Baroda","Hyderabad","Bengaluru");

        List<String> cityAndLength = cities.stream()
                .filter(c->c.startsWith("B")&& c.length()>6)
                .collect(Collectors.toList());

        System.out.println(cityAndLength);
    }
}
