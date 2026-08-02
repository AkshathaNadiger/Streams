import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaximumNo {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5);

        Optional<Integer> max = nums.stream().max((a, b)->a-b);

        System.out.println(max.get());
    }
}
