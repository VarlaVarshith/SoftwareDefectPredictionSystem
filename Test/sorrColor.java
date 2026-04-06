import java.util.Arrays;
import java.util.Comparator;

public class sorrColor {

    public static void main(String[] args) {
        String[] words = {"apple", "banana", "orange", "grape", "kiwi"};

        System.out.println(Arrays.toString(words));

       
        Arrays.sort(words, Comparator.comparingInt(String::length));

        System.out.println(Arrays.toString(words));
    }
}
