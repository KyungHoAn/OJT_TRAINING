package quiz1214.md1214.no7;

import java.util.Scanner;

public class StockApp {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		Product product = new Product("노트", 2000, 5);

		while (true) { // true 가 될동안 사용한다.

			System.out.println("1. 조회  2. 입고  3. 판매  0. 종료");
			System.out.print("메뉴 입력: ");

			int menu = scanner.nextInt();

			if (menu == 1) {
				System.out.println(
						product.getName() + " / " +
						product.getPrice() + "원 / 재고 " +
						product.getStock() + "개");

			} else if (menu == 2) {

				System.out.print("입고 수량: ");
				int quantity = scanner.nextInt();

				if (product.receive(quantity)) {
					System.out.println("입고 완료");
				} else {
					System.out.println("입고 실패");
				}

			} else if (menu == 3) {

				System.out.print("판매 수량: ");
				int quantity = scanner.nextInt();

				if (product.sell(quantity)) {
					System.out.println("판매 완료");
				} else {
					System.out.println("판매 실패: 수량 또는 재고를 확인하세요.");
				}

			} else if (menu == 0) {

				System.out.println("프로그램 종료");
				break;

			} else {
				System.out.println("잘못된 메뉴입니다.");
			}
		}

		scanner.close();
	}
}