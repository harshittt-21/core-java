package arrays;

import java.util.Scanner;

public class basics {
    public static void main(String[] args) {
//        int [] arr= {6,19,6,7};
//        System.out.println(arr[2]);
//        arr[3] = 34;
        Scanner sc =  new Scanner(System.in);
        int[] arr2 = new int[4];


        for(int i = 0; i < arr2.length; i++){
                arr2[i] = sc.nextInt();

        }
        for(int i = 0; i < arr2.length; i++){
            System.out.print(arr2[i]+" ");
        }

    }
}
