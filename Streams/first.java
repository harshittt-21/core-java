package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class first {
    public static void main(String[] args) {
        List<Integer>numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);
        //even num
        Stream<Integer> integerStream = numbers.stream();
        Stream<Integer> integerStream2 = integerStream.filter(p2);
        List<Integer> evennum = integerStream2.toList();
        System.out.println(evennum);

        // 2nd
        List<Integer> integstream = numbers.stream()
                .filter((integer)->integer%2==0)
                .toList();
        System.out.println(integstream);
    }
//    static Predicate<Integer> p = new Predicate<Integer>(){
//        public boolean test(Integer integer){
//            int remainder =  integer%2;
//            if(remainder ==0)
//                return true;
//            return false;
//        }
//    };

    static Predicate<Integer> p2 = ( integer)->integer%2==0;
}
