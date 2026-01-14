package FunctionalProgramming.InBuilt;

import java.util.function.BiConsumer;

public class BiconsumerDemo {
    public static void main(String[] args) {
        BiConsumer<Integer,Integer> addConsumer = (a, b)->System.out.println("Add: "+ a+b);

        addConsumer.accept(10,20);
    }
}
