package modifiers.zoo;

public class dog extends Animal{
    public dog(String name){
        super(name,"bark");
    }
    public void wagtail(){
        System.out.println(getName()+" is wagging its tail");
    }

    private String getName(){
        return getClass().getSimpleName();
    }

    public void setDogSound(String newSound){
        changeSound(newSound);
    }

}
