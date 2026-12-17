package quiz1215.no1;

public class ChangeApp {
	public static void main(String[] args){
		int price = 6350;
		int paaid = 10000;
		int Change = paaid - price;
		int thousand = Change / 1000;
		int fivehundred = Change % 1000;

		System.out.println("거르슴돈 : " + Change);
		System.out.println("1000원 : " + thousand + "개");
		System.out.println("500원 : " + fivehundred / 500 + "개");
		System.out.println("100원 : " + fivehundred / 600 + "개");
		System.out.println("50원 : " + fivehundred / 650 + "개");
	}
}
