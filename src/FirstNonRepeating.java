import java.util.Optional;

public class FirstNonRepeating {
    public static void main(String[] args) {

        String word = "chocolate";

        Optional<Character> out = word.chars().mapToObj(c->(char) c)
                .filter(ch->word.indexOf(ch)==word.lastIndexOf(ch))
                .findFirst();

        System.out.println(out.get());
    }
}
