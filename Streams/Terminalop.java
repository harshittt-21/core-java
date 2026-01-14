package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Terminalop {
    public static void main(String[] args) {
        //reduce()
        List<Integer> nums = Arrays.asList(10,2,13,43);
        Stream<Integer> intst = nums.stream();
//        int sum = intst.reduce(0,(acc,num)->acc+num); accumulator
        int sum = intst.reduce(0, Integer::sum);
        System.out.println(sum);
        //collct()
        List<Integer> evennum = nums.stream().filter(x->x%2==0).collect(Collectors.toList());
        System.out.println(evennum);
        //find & match
        System.out.println( nums.stream().findAny().get());

        System.out.println(nums.stream().anyMatch(n->n==43));

        //iteration
        nums.stream().forEach(System.out::println);


    }
}
