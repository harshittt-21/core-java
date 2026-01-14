package ExceptionHandling;

//💡 2️⃣ throws — used in the method signature
//
//👉 Used to declare that a method might throw an exception.
//
//It’s like a warning label to whoever calls the method:
//1️⃣ throw — used inside a method
//
//👉 Used to actually throw an exception object.
//
//It’s like saying:
//
//“Here, take this exception and stop running this part of code!”
class BookunavailableException extends Exception{
    public BookunavailableException(String message) {
        super(message);
    }
}
class InvalidMemberException extends Exception{
    public InvalidMemberException(String message) {
        super(message);
    }
}
class library{
    int availableBooks = 3;
    public void borrowBook(String memberName,int bookRequested) throws Exception {
       if(bookRequested>availableBooks)
        throw new BookunavailableException("not enough books");
       if(bookRequested<0)
           throw new Exception("invalid");
       if(memberName==null || memberName.isEmpty())
           throw new InvalidMemberException("not a valid member");
    }

}
public class LibraryManagement {
    public static void main(String[] args) {
        library library =  new library();
    try{
        library.borrowBook("John",5);

    }catch(BookunavailableException e){
        e.printStackTrace();
    } catch(Exception e){
       // e.printStackTrace();
        System.out.println("exception: "+e.getMessage());
    }
    }
}
//public void borrowBook(int bookRequested){
//    try{
//        if(bookRequested>availableBooks)
//            throw new Exception("not enough books");
//    } catch(ArrayIndexOutOfBoundsException e){
//        System.out.println("book doesnt exist");
//    } catch(Exception e){
//        System.out.println(" exception");
//    } finally{
//        System.out.println("finally");
//    } //you can write only try w/o catch with finally block
//}