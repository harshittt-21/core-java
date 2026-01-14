package classandobjects;

public class dotdotdot {
    public static void main(String[] args) {
        int s = sum(1,2,31,2);
        System.out.println(s);
    }
    public static int sum(int ... a){
        int sum = 0;
        for(int i:a){
            sum += i;
        }
        return sum;
    }
}
