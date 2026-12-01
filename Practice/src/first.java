import java.util.Arrays;
import java.util.*;
import java.util.function.Predicate;

//interface functional_interface{
//
//}
public class first {
    public static void main(String[] args) {

//        Predicate<Integer> func = n-> n%2==0;
//        System.out.println(func.test(10));
//        System.out.println(func.test(3));

//        Predicate<Double> eligible = p->p>=60;
//        System.out.println(eligible.test(60.01));
//        System.out.println(eligible.test(59.9));

        Predicate<Integer> greater = n-> n>10;
        Predicate<Integer> isOdd = greater.negate();
        Predicate<Integer> isEven = n-> n%2==0;

        Predicate<Integer> result = greater.and(isEven);

        System.out.println(result.test(10));
        System.out.println(result.test(60));
        System.out.println(isOdd.test(20));

        List<Integer> numbers = Arrays.asList(10 , 15  , 20 , 25 , 30 );
        numbers.stream().filter(isEven).forEach(System.out::println);

    }
}
