import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {

        List<Integer> input = Arrays.asList(1,2,4,3,2,6,4,8,1,5,8,9,0,7,1,4,2,5);

        List<Integer> output = input.stream().distinct().collect(Collectors.toList());

        System.out.println(output);

    }
}
