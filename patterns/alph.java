package patterns;

import java.util.Scanner;

public class alph {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter numb of rows and columns: ");
        int n=sc.nextInt();
        for(int j=1;j<=n;j++){
            for(int k=1;k<=n;k++){
                System.out.print((char)(k+64)+" ");
            }
            System.out.println();
        }
    }
}
