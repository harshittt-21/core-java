package modifiers;


import modifiers.zoo.dog;

public class test {
    public static void main(String[] args) {
//        School.getInstance();
//        School.getInstance();
//        School.getInstance();

        dog dog = new dog("pinku");
        dog.makeSound();
        dog.setDogSound("woof");
        dog.makeSound();

    }
}
