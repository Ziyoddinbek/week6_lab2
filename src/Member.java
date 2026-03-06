import java.util.List;
import java.util.ArrayList;


public class Member extends Person{
    private List<String> borrowed;
    public Member(String name, int id, int age) {
        super(name, id, age);
        borrowed = new ArrayList<>();
    }
    public void borrow(String namebook) {
        borrowed.add(namebook);
        System.out.println(name + " borrowed" + namebook);
    }
    public void returnbook(Librarian librarian, String namebook){
        if (borrowed.remove(namebook)){
            librarian.addbook(namebook);
            System.out.println(name+ " returned "+namebook);
        }
        else {System.out.println("Book not found");}
    }

    public void viewborrowed(){
        System.out.println("Borrowed books: "+borrowed);
    }
}

