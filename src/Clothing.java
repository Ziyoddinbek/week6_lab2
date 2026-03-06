public class Clothing extends Product {
    private String size;
    private String color;

    public Clothing(int productID, String name, double price, String size, String color) {
        super(productID, name, price);
        this.size = size;
        this.color = color;
    }

    public void checkSizeAvailability() {
        System.out.println("Available Size: " + size);
        System.out.println("Color: " + color);
    }
}