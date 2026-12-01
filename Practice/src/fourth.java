import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Supplier;
public class fourth {
    public static void main(String[] args) {

        Supplier<String> message = ()-> "Welcome";
        System.out.println(message.get());

        Supplier<Integer> randomNumber = ()-> new Random().nextInt(100);
        System.out.println(randomNumber.get());

        Supplier<Date> print = ()->new Date();
        System.out.println(print.get());

        Supplier<LocalDateTime> print1 = ()->LocalDateTime.now();
        System.out.println(print1.get());

    }
}
