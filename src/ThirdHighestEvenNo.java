import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ThirdHighestEvenNo {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,6,7,4,8,20,12,5,3,40,60,80);

        Optional<Integer> even = nums.stream()
                .filter(n->n%2==0)
                .sorted((a,b)->(b-a))
                .skip(2)
                .findFirst();

        System.out.println(even.get());



    }
}
