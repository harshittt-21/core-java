package classandobjects;

public class swap {
    public static void swp(int a,int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println(a+" "+b);

    }

    public static void main(String[] args) {
        swp(21,23) ;

    }
}
