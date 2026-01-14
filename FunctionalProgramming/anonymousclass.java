package FunctionalProgramming;

public class anonymousclass {
    interface Greeting {
        void sayHello();
    }

    public class Main {
        public static void main(String[] args) {
            // Anonymous class implementing Greeting
            Greeting g = () -> System.out.println("Hello! This is an anonymous class.");
//            Greeting g = new Greeting() {
//                public void sayHello() {
//                    System.out.println("Hello! This is an anonymous class.");
//                } };
            g.sayHello();
        }
    }

}

//class Animal {
//    void makeSound() {
//        System.out.println("Animal makes sound");
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        // Anonymous class extending Animal
//        Animal dog = new Animal() {
//            void makeSound() {
//                System.out.println("Dog barks!");
//            }
//        };
//
//        dog.makeSound();
//    }
//}

