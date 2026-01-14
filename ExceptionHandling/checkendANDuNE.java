package ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class checkendANDuNE {
    public static void main(String[] args) {
        try{
            FileReader filereader = new FileReader("abc.txt");
        } catch(FileNotFoundException e){
      //       throw new RuntimeException(e);
        }
    }
}
////try{
//}
//catch{
//
//        }
//finally{
//    always executed
//        }