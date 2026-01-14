package arrays;

public class evenoddind {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        add(arr);


    }
    public static void add(int[] arr2){
        for(int i=0;i<arr2.length;i++){
            if(i%2==0){
                arr2[i]=arr2[i]+10;
            }
            else{
                arr2[i]=arr2[i]*2;
            }
        }
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }
    }
}
