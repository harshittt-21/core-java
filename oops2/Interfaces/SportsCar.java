package oops2.Interfaces;

import java.io.Serializable;

public class SportsCar implements CarControls, Serializable {
    @Override
    public void turnright() {
        System.out.println("sports right");
    }

    @Override
    public void turnleft() {
        System.out.println("sports left");
    }

    @Override
    public void applybrakes() {
        System.out.println("sports brake");
    }
}
