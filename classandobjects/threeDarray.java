package classandobjects;

public class  threeDarray {
    public static void main(String[] args) {
        int[][][] arr = new int[2][2][2];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    arr[i][j][k] = (int)(Math.random() * 10);  // 0 to 9
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println("-----");
        }
    }

}
