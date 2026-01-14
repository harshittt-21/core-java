package classandobjects;

public class    array {
    public static void main(String[] args) {
//        int nums[] = new int[4];
//        nums[1] = 45;
//        nums[2] = 55;
//        nums[0] = 45;
//        nums[3] = 55;
//
//        for (int i = 0; i < nums.length; i++) {
//            System.out.println(nums[i]);
//
//        }
        int nums[][]=new int[3][4];
        for(int i =0;i<3;i++){
            for(int j =0;j<4;j++){
                nums[i][j]=(int)(Math.random()*10);
            }

        }



//        for(int i =0;i<3;i++){
//            for(int j =0;j<4;j++){
//                System.out.print(nums[i][j]+" ");
//            }
//            System.out.println();
//        }
        for(int n[] : nums)
        {
            for(int m: n){
                System.out.println(m+ " ");
            }
            System.out.println();
        }

    }
}
