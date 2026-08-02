import java.util.Arrays;
import java.util.List;

public class Skip {

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(4,1,6,2,3,5);

        //Here it skips first two elements
        input.stream().skip(2).forEach(n-> System.out.println(n));
    }
}
