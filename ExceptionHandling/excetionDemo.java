package ExceptionHandling;

public class excetionDemo {
    public static void main(String[] args) {
//        int a = 10;
//        int result = a/0; //exception arithmetic
//        System.out.println("done");

        try{
            int result = 10/0;
        }catch(Exception e){
            System.out.println("In catch block");
        }
        System.out.println("done  ");
    }
}

//exception hierarchy THROWABLE[ROOT] KE 2 CHILD CLASSES EXCEPTION AND ERROR

