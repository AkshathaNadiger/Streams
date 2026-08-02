import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Even {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,4,2,7,8,5,6,10,40,20);

        List<Integer> even = nums.stream()
                .filter(n->n%2==0)
                .map(n->n*10)
                .collect(Collectors.toList());

        System.out.println(even);
    }
}
