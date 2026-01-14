package oops;

import oops.animals.Cat;
import oops.animals.animal;
import oops.animals.dog;

public class testp {
    public static void main(String[] args) {
        animal ani= new animal();
        ani.makesound();

        animal Dog = new dog();  //reference animal ka obj dog ka  [upcasting]
        Dog.makesound();
//        Dog.saybye(); //cant call cause reference is animal

        animal c = new Cat();
        c.makesound();

        dog myd =(dog) Dog;  //downcasting



    }


}

