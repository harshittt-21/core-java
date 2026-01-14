package arrays;

public class passarrtomethods {
    public static void main(String[] args) {
        int []arr = {10,20,30,40,50,60,70,80,90,100};
        change(arr);
        System.out.println(arr[2]);
    }
    public static void change(int []arr2){
        arr2[2]=arr2[2]+1;

    }
}
