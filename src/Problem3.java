public class Problem3 {
    public static void main(String[] args) {
        Electronics laptop = new Electronics(123, "MAcbook", 900, "2 Years", "Apple");
        Clothing tshirt = new Clothing(124, "T-Shirt", 300, "L", "Black");
        Book javaBook = new Book(125, "Java Programming", 50, "James Gosling", "978-1234567890");

        System.out.println("=== Electronics Product ===");
        laptop.displayProductDetails();
        laptop.getWarrantyDetails();

        System.out.println();

        System.out.println("=== Clothing Product ===");
        tshirt.displayProductDetails();
        tshirt.checkSizeAvailability();

        System.out.println();

        System.out.println("=== Book Product ===");
        javaBook.displayProductDetails();
        javaBook.getAuthorInfo();
    }
}