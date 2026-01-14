package classandobjects;


public class cat {
    public static void main(String[] args) {
        animal a = new animal();
        a.name = "bob";
        animal cat = makecatuppercase(a);
        System.out.println(cat.name);
        System.out.println(a.name);

    }

    private static animal makecatuppercase(animal animal) {
        animal.name = animal.name.toUpperCase();
        return animal;


    }
}

class animal{
    String name;
    int age;
    void makesound(){
        System.out.println("Some sound");
    }
}
