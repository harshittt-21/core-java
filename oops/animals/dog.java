package oops.animals;

public class dog extends animal {
        @Override
        public void makesound(){
            System.out.println("woof");  //override
        }
        public void saybye(){
            System.out.println("handsup");
        }
}
