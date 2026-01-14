package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Sources {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1,2,3,4,5,6,7,8);
        Stream<Integer> intstream = num.stream();
        intstream.forEach(System.out::println);

        int[]numarray ={1,2,3,4,5};
        IntStream arrayStream = Arrays.stream(numarray);
        arrayStream.forEach(System.out::println);

        Stream<String> stringStream = Stream.of("a","b","c","d");
        Stream<Integer> intstream1 = Stream.iterate(0,n->n+2);
        intstream1.forEach(System.out::println);


     }
}
