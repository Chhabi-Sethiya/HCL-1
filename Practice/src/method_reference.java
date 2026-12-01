import java.util.Arrays;
import java.util.function.Function;
import java.util.*;

public class method_reference {
    public static void main(String[] args) {
        Function<String , Integer> convert = Integer::parseInt;
        System.out.println(convert.apply("100"));

        List<String> names = Arrays.asList("Chhabi" , "Nitya" , "Ashmit");
        names.sort(String::compareToIgnoreCase);
        System.out.println(names);

    }
}
