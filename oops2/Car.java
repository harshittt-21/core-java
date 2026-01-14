package oops2;

public class Car {
    String name;
    private int speed;
    String color;

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public Car(String name, String color, int speed){
        System.out.println("const called");
        this.name = name;
        this.color = color;          // If we don't use 'this' here, the parameters will assign values to themselves.
                                    // 'this' refers to the current object (the one being created by the constructor).
        this.speed = speed;
    }
    void drive(){
        System.out.println(name+" is driving at "+speed);
    }
}
