package FunctionalProgramming.InBuilt;

import java.util.function.BiFunction;

public class BiFunctiondemo {
    public static BiFunction<Integer, Integer, Integer> addFunction=(a, b)-> a + b;
    public static void main(String[] args) {
        System.out.println(addFunction.apply(10,20));
    }
}
