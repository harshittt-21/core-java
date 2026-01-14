package CollectionFramework.PracticeProject;

import java.util.*;

public class UserManagement {
    public static void main(String[] args) {
//        Set<String> user1Role= new HashSet<>(Arrays.asList("Admin","User"));
//        User user1 = new User("Alice",true,user1Role);
        List<User> users = new ArrayList<>();

        users.add(new User("Alice",true, new HashSet<>(Arrays.asList("admin","User"))));
        users.add(new User("bob",false, new HashSet<>(Arrays.asList("User"))));
        users.add(new User("Charles",true, new HashSet<>(Arrays.asList("Manager"))));

        //remove inactive user
        Iterator<User> iterator =  users.iterator();
        while (iterator.hasNext()) {
            User user = iterator.next();
            if (!user.isActive()) {     // remove INACTIVE users
                iterator.remove();
            }
        }


        System.out.println("active users: ");

        for(User user:users){
            System.out.println(user.getName());
        }



    }
}
