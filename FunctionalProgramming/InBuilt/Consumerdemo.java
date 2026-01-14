package FunctionalProgramming.InBuilt;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Consumerdemo {
    public static void main(String[] args) {
        //Consumer<String> consumer1 =(str) -> System.out.println(str);
        Consumer<String> consumer1 = System.out::println;
        consumer1.accept("hello");
        Consumer<String> consumer2 = str-> System.out.println(str.length());
        consumer2.accept("bye");

        List<Integer> nums = Arrays.asList(1,2,4,3,5,6,7);

        Consumer<Integer> multiplybytwo = n-> System.out.println(n*2);
        nums.forEach(multiplybytwo);
    }
}
