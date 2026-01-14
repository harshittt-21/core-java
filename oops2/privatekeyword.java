package oops2;

public class privatekeyword {
    public static void main(String[] args) {
        Student std = new Student();
        //std.roll_No = 23;
        //System.out.println(std.roll_No);
        std.print();

        std.name="herw";
        std.cgpa=5.9;
        std.print();
    }


}
 class Student{
    String name;
    private int roll_No=56;
    double cgpa;
    void print(){
        System.out.println(roll_No+" "+name+" "+cgpa);
    }
}

