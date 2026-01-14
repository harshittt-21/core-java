package oops.humans;

public class child extends Parent{
    public child(){
        System.out.println("c constructor called");
    }
    public void childMethod(){
       super.parentMethod();
        System.out.println("child method called");
    }
}
