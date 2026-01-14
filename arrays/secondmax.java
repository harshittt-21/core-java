package arrays;

public class secondmax {
    public static void main(String[] args) {
        int []num = {21,12,13,31,14};
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for(int i=0;i<num.length;i++){
            if(num[i]>max){
                max = num[i];
            }
        }
        for(int i=0;i<num.length;i++){
            if(num[i]>smax&&num[i]!=max){
                smax = num[i];
            }
        }
        System.out.println(max);
        System.out.println(smax   );
    }
}
