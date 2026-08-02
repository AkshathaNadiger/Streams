import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BrandsFilter {
    public static void main(String[] args) {
        List<String> brands = Arrays.asList("samsung","nokia","lg","bosch","apple","realme","micromax","sony");

        List<String>  processed = brands.stream()
                                 .filter(b->b.startsWith("s"))
                                 .map(word->word.toUpperCase())
                                 .collect(Collectors.toList());

        System.out.println("Result after filtering and processing: "+processed);

    }
}
