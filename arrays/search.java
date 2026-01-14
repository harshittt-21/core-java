package arrays;

import java.util.Scanner;

public class search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int [] arr = new int[n];
        for(int i =0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target = 12;
        boolean flag = false;
        for(int j =0;j<arr.length;j++){
            if(arr[j]==target) {
                flag = true;
                break;
            }

        }
        if(flag) System.out.println("target exists");
        else System.out.println("target doesnt exists");
    }
}
