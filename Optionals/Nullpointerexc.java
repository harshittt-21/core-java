package Optionals;

import java.util.Optional;

public class Nullpointerexc {
    public static void main(String[] args) {
//        String name=null;
//        //System.out.println(name.length());  //null so  null pointer excep
//        if(name!=null){
//            System.out.println(name.length());
//        }
//        else {
//            System.out.println("null excep");
//        }

        //optionals = a container where there maybe something or not
        Optional<String> optionalString = Optional.of("java");
        System.out.println(optionalString);

        Optional<String> emp = Optional.empty();
        System.out.println(emp);

        Optional<String> may= Optional.ofNullable(null);
        System.out.println(may);

        //checking values
        System.out.println(optionalString.isPresent());
        System.out.println(may.isPresent());
        System.out.println(may.isEmpty());

        //get not suitable for retrieval
        System.out.println(optionalString.get());
        System.out.println(may.get()); //error
        


    }
}
