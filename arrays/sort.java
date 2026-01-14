package arrays;

import java.util.Arrays;

public class sort {
    public static void main(String[] args) {
        int [] arr = {4,1,2,5,6,7,-1};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }
    public static void print(int[]x){
        for(int i=0;i<x.length;i++){
            System.out.print(x[i]+" ");
        }
        System.out.println();
    }
}
