package CollectionFramework;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        Map<Integer,String> userMap= new HashMap<>();
        userMap.put(1,"Syrie");
        userMap.put(2,"bob");
        userMap.put(3,"charles");

        System.out.println("user with id 2: "+userMap.get(2));

        System.out.println("All users: ");

        for(Map.Entry<Integer,String>entry : userMap.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }
}
