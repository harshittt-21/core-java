package oops2.Inheritance;

public class Car extends Vehicle {
    private int doors;

    public Car(String brand,int speed,int doors){
        super(brand,speed);//sends it to parent class can use this.brand = brand here too but if its private in parent class then error
        this.doors=doors;
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    @Override
    public void sound(){
        System.out.println("whoosh");
    }

    @Override
    public void displayInfo(){
        System.out.println(getBrand()+" "+ doors+" " +getSpeed());
    }
}
