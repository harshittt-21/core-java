package arrays;

import java.util.Scanner;

public class sumANDmax {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        int[]arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();

        }
//        int max = arr[0];
//        for(int i=0;i<n;i++){
//            if(arr[i]>arr[0]){
//                max = arr[i];
//            }
//
//
//        }
//        System.out.println(max);
        int sum = 0;
        for(int i=0;i<n;i++){
            sum +=arr[i];
            }
        System.out.println(sum);

        }

        String[] ar = {"abhi","ram","gun"};

    }

