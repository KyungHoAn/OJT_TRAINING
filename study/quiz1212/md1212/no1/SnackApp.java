package quiz1212.md1212.no1;

public class SnackApp {
	public static void main(String[] args) {
		int a = 10000;
		int Snacks = 1500;
		int Beverage = 2000;
		int S = Snacks * 3;
		int B = Beverage * 2;
		int total = S + B;
		int Change = a - total;

		System.out.println("과자 금액: " + S);
		System.out.println("음료 금액: " + B);
		System.out.println("전체 금액: " + total);
		System.out.println("거스름돈 : " + Change);

	}
}
