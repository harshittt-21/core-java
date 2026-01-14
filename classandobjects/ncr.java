package classandobjects;

import java.util.Scanner;

public class ncr {
    public static int fact(int x){
        for(int i=1;i<=x;i++){
            x*=i;

        }
        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        int ncr =  fact(n)/fact(r)*fact(n-r);
        int npr = fact(n)/fact(r);
        System.out.println(ncr + " "+npr );

    }
}
