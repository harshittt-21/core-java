package oops2.Encapsulation;

class Car{
    private String name;
    private int speed;
    private String color;

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        if(speed<0){
            speed=0;
        }
        this.speed = speed;
    }

    public Car(String name, String color, int speed){
        System.out.println("const called");
        this.name = name;
        this.color = color;          // If we don't use 'this' here, the parameters will assign values to themselves.
                                      // 'this' refers to the current object (the one being created by the constructor).
       // this.speed = speed;
        setSpeed(speed);
    }
    void drive(){
        System.out.println(name+" is driving at "+speed);
    }
}

public class Encaps {
    public static void main(String[] args) {
        Car car1 = new Car("toyota","blue",-125);
        Car car2 = new Car("toyota","green",131);

        car1.setSpeed(-131);
        car1.drive();

//        int speed1 = car1.getSpeed();
//        System.out.println(speed1);
    }
}
