import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class RepeatingChar {
    public static void main(String[] args) {
        String word = "programming";
        HashSet<Character> set=  new HashSet<>();

       List<Character> repeat = word.chars().mapToObj(c->(char) c)
               .filter(ch->!set.add(ch)).collect(Collectors.toList());

        System.out.println(repeat);
    }
}
