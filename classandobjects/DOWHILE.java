package classandobjects;

import java.util.Scanner;

public class DOWHILE {
    public static void main(String[] args) {
        //count digits
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter a number: ");
//        int n=sc.nextInt();
//        if(n==0){n=1;}
//        int count = 0;
//        while(n!=0){
//            n/=10;
//            count++;
//        }
//        System.out.println(count);

        //sum of digits
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter a number: ");
//        int n=sc.nextInt();
//
//        int sum = 0;
//        while(n!=0){
//            int x = n%10;
//            sum +=x;
//            n=n/10;
//        }
//        System.out.println((sum>0) ? sum : -sum);


        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number: ");
        int n=sc.nextInt();

        int rev = 0;
        while(n!=0){
            int x = n%10;
            rev *=10;
            rev+=x;
            n=n/10;
        }
        System.out.println(rev);
    }
}
