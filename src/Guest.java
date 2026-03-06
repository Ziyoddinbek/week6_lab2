public class Guest extends Person{
    public Guest(String name, int id, int age){
        super(name, id, age);
    }

    public void viewCatalog(Librarian librarian){
        System.out.println(name+" is viewing the books");
        librarian.viewLibraryBooks();
    }
}
