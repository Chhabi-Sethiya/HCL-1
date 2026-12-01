import java.util.*;
import java.util.function.Consumer;

class Student{
    String name ;
    int age;

    Student(String name , int age){
        this.name = name;
        this.age = age;
    }
}

public class third {
    public static void main(String[] args) {
//        Consumer<String> print = name -> System.out.println(name);
//        print.accept("Chhabi");

        Consumer<Student> display = s-> {
            System.out.println("Name : " + s.name);
            System.out.println("Age : " + s.age);
        };

            Student s = new Student("Chhabi" , 21);
            display.accept(s);
        }
    }

