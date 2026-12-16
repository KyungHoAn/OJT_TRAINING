package quiz1214.no7;

public class Product {
    private String name;
    private int price;
    private int stock;


    public Product(String name, int price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public Product(){

    }


    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }


    public boolean receive(int quantity) {

        if (quantity <= 0) {
            return false;
        }

        stock += quantity;
        return true;
    }


    public boolean sell(int quantity) {

        if (quantity <= 0 || quantity > stock) {
            return false;
        }

        stock -= quantity;
        return true;
    }
}
































