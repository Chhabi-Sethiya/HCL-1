import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.*;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Employee{
    String name;
    int salary;

    Employee(String name , int salary){
        this.name = name;
        this.salary = salary;
    }
}
public class Project_1 {
    public static void main(String[] args) {
        List<Employee> record = new ArrayList<>();
        record.add(new Employee("Kavya" , 30000));
        record.add(new Employee("Chhabi" , 50000));
        record.add(new Employee("Nitya" , 60000));
        record.add(new Employee("Ashmit" , 90000));

        Predicate<Employee> greater = s ->s.salary > 40000;
        record.stream().filter(greater).forEach(s -> System.out.println(s.name +" "+ s.salary));
        System.out.println();

        Function<Employee,String>  change= s->s.name.toUpperCase();
        record.forEach(s->System.out.println(change.apply(s)));
        System.out.println();

        Consumer<Employee> display = s-> System.out.println(s.name + " " + s.salary );
        record.forEach(s->display.accept(s));
        System.out.println();

        Supplier<String> supply = ()->"Sarthak";
        System.out.println(supply.get());
        System.out.println();

        record.stream().forEach(s -> System.out.println(s.name));


    }

}
