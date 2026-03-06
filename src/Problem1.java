public class Problem1 {

    public static void main(){
        Librarian librarian=new Librarian("Alish",1230, 23);
        Member member=new Member("Bobir", 1342, 19);
        Guest guest=new Guest("Mirma", 1672, 18);

        librarian.addbook("Java Programming");
        librarian.addbook("Data Structures");
        librarian.addbook("OOP Concepts");

        System.out.println();

        guest.viewCatalog(librarian);

        System.out.println();

        librarian.issueBook(member, "Java Programming");

        System.out.println();

        member.viewborrowed();
        System.out.println();

        member.returnbook(librarian, "Java Programming");

        System.out.println();

        librarian.viewLibraryBooks();
    }
}
