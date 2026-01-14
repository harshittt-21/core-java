package oops2.Inheritance;

public class Bike extends Vehicle{
    private boolean HasCarrier;

    public boolean isHasCarrier() {
        return HasCarrier;
    }

    public void setHasCarrier(boolean hasCarrier) {
        HasCarrier = hasCarrier;
    }

    public Bike(String brand, int speed,boolean HasCarrier){
        super(brand,speed);
        this.HasCarrier = HasCarrier;
    }

    @Override
    public void sound(){
        System.out.println("vroom");
    }

    @Override
    public void displayInfo(){
        System.out.println(getBrand()+ HasCarrier +getSpeed());
    }
}
