import java.util.*;
import java.util.function.Function;

public class second {
    public static void main(String[] args) {
        Function<Integer , Integer> square = n->n*n;
        Function<Integer , Integer> add = n-> n+5;
        Function<Integer , Integer> result = square.andThen(add);
        Function<Integer , Integer> result1 = square.compose(add);

        System.out.println(square.apply(5));
        System.out.println(result.apply(5));
        System.out.println(result1.apply(5));
    }
}
