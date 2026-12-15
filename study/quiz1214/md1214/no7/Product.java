package quiz1214.md1214.no7;

public class Product {
	private String name;
	private int price;
	private int stock;

	public Product(String name, int price, int stock) {
		this.name = name;
		this.price = price;
		this.stock = stock;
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

	// 입고
	public boolean receive(int quantity){
		if (quantity > 0){
			stock += quantity;
			return true;
		}
		return false;
	}

	// 판매
	public boolean sell(int quantity) {
		if(quantity > 0 && quantity <= stock) {
			stock -= quantity;
			return true;
		}
		return false;
	}
}

