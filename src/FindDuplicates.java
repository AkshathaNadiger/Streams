import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class FindDuplicates {

    public static void main(String[] args) {

        List<Integer> input = Arrays.asList(1, 2, 3,4,5,5,4,6,1);

        HashSet<Integer> set = new HashSet<>();

        List<Integer> output = input.stream().filter(element->!set.add(element)).collect(Collectors.toList());

        System.out.println(output);

    }
}
