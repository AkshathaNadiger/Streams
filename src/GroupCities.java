import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupCities {

    public static void main(String[] args) {

        List<String> city = Arrays.asList("Bangalore","Chennai","Hyderabad","Delhi","Kolkata","Mumbai","Noida","Pune");

        Map<Integer,List<String>> output = city.stream()
                .filter(w->w.length()>6)
                .collect(Collectors.groupingBy(c->c.length()));

        System.out.println(output);


    }
}
