import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindSecondHighestSalary {
    public static void main(String[] args) {

        List<Integer> salary = Arrays.asList(900,12000,10000,15000,13000,11000,13000,12000);

        //Approach->remove duplicate->sort(desc)->skip->findFirst

        Optional<Integer> optional = salary.stream()
                .distinct().
                sorted((a, b)->(b-a))
                .skip(1)
                .findFirst();

        System.out.println(optional.get());
    }
}
