import java.util.List;
import java.util.ArrayList;

public class Librarian extends Person{
    private List<String> librarybook;
    public Librarian(String name, int id, int age){
        super(name,id,age);
        librarybook=new ArrayList<>();
    }
    Librarian librarian=new Librarian("Alish", 1230, 23);
    public void addbook(String namebook){
        librarybook.add(namebook);
        System.out.println(namebook+" added to lib");
    }

    public void removebook(String namebook){
        if (librarybook.remove(namebook)){
            System.out.println(namebook+ " removed from lib");
        }
        else{System.out.print("Book not found");}
    }
    public void issueBook(Member member, String namebook) {
        if (librarybook.contains(namebook)) {
            librarybook.remove(namebook);
            member.borrow(namebook);
            System.out.println(namebook + " issued to " + member.name);
        } else {
            System.out.println("Book not available.");
        }
    }
    public void viewLibraryBooks() {
        System.out.println("Library Books: " + librarybook);
    }

}