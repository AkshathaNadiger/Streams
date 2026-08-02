import java.util.Arrays;
import java.util.List;

public class Sorting {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(4,1,6,2,3,5);

        input.stream().sorted().forEach(number-> System.out.println(number));
    }
}
