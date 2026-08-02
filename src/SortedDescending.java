import java.util.Arrays;
import java.util.List;

public class SortedDescending {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(4,1,6,2,3,5);

        input.stream().sorted((a,b)->(b-a)).forEach(number-> System.out.println(number));
    }
}
