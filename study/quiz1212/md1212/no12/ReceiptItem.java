package quiz1212.md1212.no12;

public class ReceiptItem {
    private String name;
	private int price;
	private int quanitity;

	public ReceiptItem(String name, int prive, int quanitity) {
		this.name = name;
		this.price = prive;
		this.quanitity = quanitity;
	}

	public int getAmount() {
		return price * quanitity;
	}

	public void printInfo() {
		System.out.println(name + " : " + getAmount() + "원");
	}

}
