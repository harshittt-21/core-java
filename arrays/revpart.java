package arrays;

public class revpart {
    public static void main(String[] args) {
        int []arr ={1,2,3,4,5,67,8};
        int i = 2, j=4;
        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int x:arr){
            System.out.println(x+ " ");
        }
    }

}
