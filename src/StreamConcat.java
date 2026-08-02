import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamConcat {

    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("Bangalore","Chennai","Hyderabad","Delhi","Kolkata"
                ,"Chennai","Mumbai","Noida","Pune");
        List<String> list2 = Arrays.asList("Kolkata","Mumbai","Noida","Pune","Mumbai");

        Stream.concat(list1.stream(),list2.stream())
                .distinct()
                .forEach(c-> System.out.println(c));
    }
}
