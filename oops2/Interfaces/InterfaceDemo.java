package oops2.Interfaces;

public class InterfaceDemo {
    public static void main(String[] args) {
        CarControls c1 = new ElectricCar();
        c1.applybrakes();

        CarControls c2 = new SportsCar();
        c2.turnleft();
    }
}
