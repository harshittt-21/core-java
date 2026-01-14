package classandobjects;

class computer{
    public void playmusic(){
        System.out.println("play music");
    }

    public String getMeAPen(int cost){
        if(cost<10){
        return "pencil";
    }
        else{
        return "pen";}
    }

}

//class add {
//    public int plus(int a,int b){
//        return a+b;
//    }                                         //METHOD OVERLOADING
//    public int plus(int a,int b,int c){
//        return a+b+c;
//    }
//    public double plus(double a,int b,int c){
//        return a+b+c;
//    }
//}

public class demo {
    public static void main(String[] args) {
        computer comp = new computer();
        comp.playmusic();
        String str = comp.getMeAPen(3);
        System.out.println(str);
    }

}



