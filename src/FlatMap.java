import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {


        List<List<String>> BrandAndProduct = Arrays.asList(Arrays.asList("Samsung","s20","SamsungM14"),
                Arrays.asList("iphone","iphone16","iphone17"),
                Arrays.asList("Redmi","RedmiNote5","Redmi12"));

        System.out.println("2d: " +BrandAndProduct);

        List<String> flateenList = BrandAndProduct.stream()
                .flatMap(list->list.stream()).collect(Collectors.toList());

        System.out.println("1d: " +flateenList);

        flateenList.stream()
                .filter(w->w.startsWith("S")&& w.length()>5)
                .forEach(word-> System.out.println(word));
    }
}
