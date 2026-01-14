public class Timeandspace {
    public static void main(String[] args) {
        int []arr= {12,13,11,12,10};
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    System.out.println("duplicate: "+arr[i]);
                    break;
                }
            }
        }
    }

}
