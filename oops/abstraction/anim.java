package oops.abstraction;

public abstract class anim {
    private int age;
    private String name;
    public abstract void sayhello();//abstract method [no body]

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void sleep(){
        System.out.println("zzzzz...");  //concrete method
    }
}
