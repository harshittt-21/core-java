package oops.humans;

public class Grandparent {
    private String name;
    private int age;
    private boolean hasSuperpowers;

    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public Grandparent(){
        System.out.println("constructor called");
        hasSuperpowers=false;
    }
    public boolean hasSuperpowers(){
        return hasSuperpowers;
    }


}
