package oops2.Inheritance;

public class Test {
    public static void main(String[] args) {
        Car c1= new Car("mahindra",80,4);
        c1.setDoors(5);
        c1.displayInfo();
        Bike b1 = new Bike("Yamaha",160,true);
        b1.displayInfo();

        Vehicle v1 = new Car("ford",200,5);
        v1.displayInfo();
        v1.sound();  //runtime poly method overriding   obj car ka h ref vehicle ka
    }


}
