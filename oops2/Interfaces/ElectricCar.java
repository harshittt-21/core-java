package oops2.Interfaces;

public class ElectricCar implements CarControls {

    @Override
    public void turnright() {
        System.out.println("ee right");
    }

    @Override
    public void turnleft() {
        System.out.println("ee left");
    }

    @Override
    public void applybrakes() {
        System.out.println("ee brakes");
    }
}
