package arrays;

import java.util.ArrayList;
import java.util.Collections;

public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer>arr = new ArrayList<>();

        arr.add(25);
        arr.add(21);
        arr.add(18);
        arr.add(12);
        arr.add(23);
        System.out.println(arr.get(2));
        arr.set(3,50);
        arr.add(1,100);
        System.out.println(arr);
        int n=arr.size();
        arr.remove(n-1);
        System.out.println(arr);
//        Collections.reverse(arr);
        int i=0 ,j=arr.size()-1;
        while(i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }
        System.out.println(arr);
        ArrayList<Character>arr2= new ArrayList<>();

    }
}
