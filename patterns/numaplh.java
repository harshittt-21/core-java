package patterns;

import java.util.Scanner;

public class numaplh {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number of rows : ");
        int n= sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1) { // odd rows - print numbers
                for (int j = 1; j <= i; j++) {
                    System.out.print(j);
                    if (j < i) System.out.print(" ");
                }
            } else { // even rows - print letters
                for (int j = 1; j <= i; j++) {
                    System.out.print((char)('A' + j - 1));
                    if (j < i) System.out.print(" ");
                }
            }
            System.out.println();

        }
    }
}
