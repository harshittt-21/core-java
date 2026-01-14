package FunctionalProgramming.InBuilt;


import java.util.function.Function;

public class FunctionInterface {
    public static Function<Integer,Integer> addfunction=(a)->a+3;
    public static Function<Integer,Integer> subfunction=(a)->a-5;
    public static Function<Integer,Integer>combinedfunction=(addfunction.andThen(subfunction));
    public static void main(String[] args) {
        System.out.println(addfunction.apply(5));
        System.out.println(subfunction.apply(6));
        System.out.println(combinedfunction.apply(9));
    }
}
