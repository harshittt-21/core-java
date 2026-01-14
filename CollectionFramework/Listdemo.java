package CollectionFramework;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

class car{
    String brand;
    car(String brand){
        this.brand = brand;
    }
}

public class Listdemo {
    public static void main(String[] args) {
        List <String> users= new ArrayList<>();
        users.add("alice");
        users.add("bob");
        users.add("charlie");
//        users.add(1);
        users.add("alice");

        System.out.println("all users: ");

        for(String user: users){
            System.out.println(user);
        }

        System.out.println("using for loop" );

        for(int i =0 ; i < users.size();i++){
            System.out.println(users.get(i));
        }

        //iterator
        Iterator<String> it = users.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        System.out.println("element using index : "+users.get(2));


        car c1 = new car("toyota");
        car c2 = new car("ford");

        List<car> carList = new ArrayList<>();

        carList.add(c1);
        carList.add(c2);

        for(car cars: carList){
            System.out.println(cars.brand);
        }


    }



}
