package FunctionalProgramming.InBuilt;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class MethodRefernces {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("eli","moon","bob");
        names.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });

        //names.forEach((name)-> System.out.println(name));
        names.forEach( System.out::println);
    }
}
