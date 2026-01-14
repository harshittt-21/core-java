package oops2.Interfaces;

public class Multipleinherit {
    interface A {
        void greet();
    }

    interface B {
        void greet();
    }

    class C implements A, B {
        public void greet() {
            System.out.println("Hello from C");
        }
    }

}
