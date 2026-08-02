import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MinimumNo {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5);

        Optional<Integer> min = nums.stream().min((a,b)->a-b);

        System.out.println(min.get());
    }
}
