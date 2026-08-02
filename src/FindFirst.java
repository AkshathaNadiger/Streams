import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirst {

    //Print first element from list
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(4,1,6,2,3,5);

        Optional<Integer> optional = input.stream().findFirst();

        System.out.println(optional.get());
    }
}
