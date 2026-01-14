package CollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
        Set<String>roles = new HashSet<>();
        roles.add("Admin");
        roles.add("Users");
        roles.add("Manager");

        for(String role : roles){
            System.out.println("roles: "+role);
        }
        //cant access with index like list because ts unordered , roles.get(2)[X]
    }
}
