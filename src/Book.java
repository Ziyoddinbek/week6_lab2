public class Book extends Product {
    private String author;
    private String isbn;

    public Book(int productID, String name, double price, String author, String isbn) {
        super(productID, name, price);
        this.author = author;
        this.isbn = isbn;
    }

    public void getAuthorInfo() {
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
    }
}