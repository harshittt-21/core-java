package FunctionalProgramming;

@FunctionalInterface  //interface with only 1 abstract method
interface  BookAction{
    void perform();
}
interface Operation{
    int add(int a, int b);
}

//lambda = implementation to func interface   [parameter-> expression body   ()->{}]
public class functionalInterface {
    public static void main(String[] args) {
        BookAction action = new BookAction() {
            @Override
            public void perform() {
                System.out.println("action performed");
            }
        };
        BookAction action2 = ()->System.out.println("action performed");

        action.perform();

        Operation operation =(a,b)->{
            return a+b;
        };
        System.out.println(operation.add(5,6));

        new Thread(()-> System.out.println("new thread created")).start();}
}
