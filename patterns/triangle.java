package patterns;

import java.util.Scanner;

public class triangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of rows : ");
        int n= sc.nextInt();

        for(int j=1;j<=n;j++){
            for(int k=1;k<=j;k++){
                System.out.print(k+" ");
            }
            System.out.println();
        }
    }
}
