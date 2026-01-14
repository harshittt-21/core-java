package classandobjects;

public class buffer {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("navin");
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        sb.append(" reddy");

        sb.deleteCharAt(4);
        sb.insert(0,"Java ");
        System.out.println(sb);
    }
}
