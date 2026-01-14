package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamsDemo {
    public static void main(String[] args) {
        //streams = assembly line or pipeline any list of object stored in collection and you want to process that convert in assembly line
        List<String> items = Arrays.asList("apple","mango","banana","melon");
//        for(String name:items){
//            System.out.println(name);
//        }
        Stream<String> stream = items.stream();
        stream.forEach(System.out::println);

        Stream<String> stream1 = items.stream();
        Stream<String>filteredStream = stream1.filter(name->name.startsWith("m"));
        filteredStream.forEach(System.out::println);


        //use case
//        filtering mapping aggregation searching iteration

        //stream pipeline: source -> intemediate opern -> terminal opern

    }
}
