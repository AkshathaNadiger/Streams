import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class BrandsUpper {
    public static void main(String[] args) {

        //Collection
        List<String> brand = Arrays.asList("samsung","nokia","lg","bosch","apple","realme","micromax","sony");

        System.out.println("input:"+ brand);

        //Process the collection Task-> convert/Tranform all the list to upperCase

        //1.Convert the collection list to Stream object
        Stream<String> stream = brand.stream();

        //Note: To filter we use .filter

        //2.Apply processing logic(intermediate or terminal) here we use map(Covert/TRansform)
        Stream<String > upperCaseStream = stream.map(word->word.toUpperCase());

        //3. Collect the result / terminate the stream
        List<String> processedBrands =  upperCaseStream.collect(Collectors.toList());

        //4. Print the processed result
        System.out.println("processed: "+ processedBrands);

        //All in one line
        List<String> processedBrands1 = brand.stream().map(w->w.toUpperCase()).collect(Collectors.toList());

        System.out.println("processedOneLine: "+ processedBrands1);
    }
}
