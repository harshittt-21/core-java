package classandobjects;

class Mobile {
    static String name;
    String brand;
    int price;
    public void show(){
        System.out.println(name +":"+ brand +":"+ price);
    }
}

public class stat {


    public static void main(String[] args) {
        Mobile obj1 = new Mobile();
        obj1.name = "iphone";
        obj1.brand = "IPHONE 16";
        obj1.price = 190;


        Mobile obj2 = new Mobile();
        obj2.name = "samsung";
        obj2.brand = "SAMSUNG s16";
        obj2.price = 190;
        obj1.show();
        obj2.show();

    }
}
