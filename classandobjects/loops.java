package classandobjects;

import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
//        for(int i=1;i<=5;i++){
//            System.out.println(i);
//            System.out.println(6-i);
//        }
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number: ");
        int n = sc.nextInt();
        boolean x= true;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
               x =false ;
                break;

        }
        }
        if(x==false){
            System.out.println("composite");
        }
        else{
            System.out.println("not composite");
        }

    }

}
