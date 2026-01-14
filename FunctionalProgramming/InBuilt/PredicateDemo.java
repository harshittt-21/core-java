package FunctionalProgramming.InBuilt;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
        Predicate<Integer> iseven=n->n%2==0;
        System.out.println(iseven.test(10));

        BiPredicate<Integer,Integer> isSumEven =(a,b) -> (a+b)%2==0;
        System.out.println(isSumEven.test(20,32));

    }
}
