package oops;

import oops.animals.dog;
import oops.humans.Grandparent;
import oops.humans.Parent;
import oops.humans.child;

public class test {
    public static void main(String[] args) {
//        Student student = new Student();
//
//        student.setAge(20);
//        System.out.println(student.getaAge());
//
//        bank bnk = new bank();
//        bnk.deposit(2000);
//        bnk.withdraw(1500);
//        System.out.println(bnk.getBalance());
//          dog dog = new dog();
//          dog.makesound();
//
//          Parent parent = new Parent();
//          parent.setAge(45);
//          parent.setName("aman");
//
//          child child = new child();
//          child.setAge(18);
//          System.out.println(child.hasSuperpowers());;

           child Child = new child();  //const called first grand then par then child
           Child.childMethod();

    }
}
