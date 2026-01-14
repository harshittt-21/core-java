package oops;

public class Student {
    public static int count=0;  //static member//if its not static har instance ki copy aur count only 1 for each class se access nhi kr payenge
    public Student(){
        count++;
    }
    static{             //static block  static initialisation
        System.out.println("hello");
    }
    private String name;
    private int rollNumber;
    private int age;

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age){
        if(age<0){
            age =0;
        }
        this.age = age;
    }
    public int getaAge(){
        return this.age;
    }

    public static void getCount(){                  //static method
        System.out.println("total students: "+count);
    }

}

