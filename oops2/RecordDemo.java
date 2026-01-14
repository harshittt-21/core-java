package oops2;

record Bike(String brand , int speed){}         //provides constructor getters 2 string method

public class RecordDemo {
    public static void main(String[] args) {
        Bike bike = new Bike("bmw",220);
        bike.brand();
        System.out.println(bike); //2string
    }
}
