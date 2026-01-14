package finallll;

public final class Car extends Vehicle{
    public int getSpeedLimit() {
        return speedLimit;
    }

    @Override
    public void accelerate(){

    }

    @Override
    public void deaccelerate(){
        
    }

    private final int speedLimit=200;

    public final void airBags(){
        System.out.println("4");
    }

}
