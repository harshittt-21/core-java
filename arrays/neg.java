package arrays;

import java.util.Scanner;

public class neg {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("enter arr size: ");
        int n=sc.nextInt();
        int []neg = new int[n];
        for(int i=0;i<n;i++){
            neg[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
           if(neg[i]<0) System.out.println(neg[i]+" ");
        }
    }
}
