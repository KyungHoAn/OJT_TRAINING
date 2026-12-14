package quiz1212.md1212.no12;

public class ReceiptApp {

	public static void main(String[] args) {

		ReceiptItem item1 = new ReceiptItem("우유", 2500, 2);

		ReceiptItem item2 = new ReceiptItem("빵", 1800, 3);

		item1.printInfo();
		item2.printInfo();

	}
}