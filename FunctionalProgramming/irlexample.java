package FunctionalProgramming;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Predicate;

public class irlexample {
    public static void main(String[] args) {
        BiFunction<String ,Double,String>formatter =(title,price)->title+"cost $"+price;
        System.out.println(formatter.apply("action figure",80.0  ));

        BiConsumer<String ,Double> formatterc =(title, price)-> System.out.println(title+"cost $"+price);
        formatterc.accept("luffy",45.99);

        //is expensive
        Predicate<Double> isExpensive = price -> price>500;
        System.out.println(isExpensive.test(812.99));
    }
}
