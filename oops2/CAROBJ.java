package oops2;

public class CAROBJ {
    public static void main(String[] args) {
        Car car1 = new Car("toyota","blue",125);
        Car car2 = new Car("toyota","green",131);

        car2.setSpeed(142);
        car2.getSpeed();

        car1.drive();
        car2.drive();
    }
}
