package quiz1212.md1212.no1;

public class SnackApp {
	public static void main(String[] args) {
		int Snacks = 1500;
		int drink = 2000;
		int pay = 10000;
	 	int total = (Snacks * 3) + (drink * 2);

		System.out.println("과자 금액 :" + Snacks * 3 + " 원");
		System.out.println("음료 금액 :" + drink * 2 + " 원");
		System.out.println("전체 금액 :" + total + " 원");
		System.out.println("거스름돈 : " + (pay - total) + " 원");
	}
}
