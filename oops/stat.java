package oops;

public class stat {
    public static void main(String[] args) {
        Student std1 = new Student();
        Student std2 = new Student();
        Student std3 = new Student();
        Student.getCount();

        System.out.println(sum(3,4));
    }

    public static int sum(int a,int b){
        return a+b;
    }
}
