package arrays;


public class reverse {
    public static void main(String[] args) {
          int []arr = {2,3,42,13,12,45,32,19};
        int i=0 , j =arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int x:arr){
            System.out.print(x+" ");
        }
//        int n=arr.length;
//        for(int l=0;l<n-1-l/2;l++){
//            int temp = arr[l];
//            arr[l]=arr[n-1-l];
//            arr[n-1-l]=temp;
//        }
//        for(int y:arr){
//            System.out.println(y+" ");
//        }
    }
}
