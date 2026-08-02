import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class LongestStringInlist {

    public static void main(String[] args) {


        List<String> list1 = Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Delhi", "Kolkata"
                , "Chennai", "Mumbai", "Noida", "Pune");
        List<String> list2 = Arrays.asList("Kolkata", "Mumbai", "Noida", "Pune", "Mumbai");

        Optional<String> output = Stream.concat(list1.stream(),list2.stream())
                .max(Comparator.comparingInt(c->c.length()));

        System.out.println(output.get());


    }
}

