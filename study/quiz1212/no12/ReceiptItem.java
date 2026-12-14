package quiz1212.no12;

public class ReceiptItem {

    private String name;
    private int price;
    private int quantity;

    public ReceiptItem(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getAmount() {
        return price * quantity;
    }

    public void printInfo() {
        System.out.println(name + ": " + getAmount() + "원");
    }

}
