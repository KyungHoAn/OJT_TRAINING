package quiz1214.md1214.no5;

import java.util.Scanner;

public class LockerApp {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int[] lockers = {0, 1, 0, 0, 1, 0};

		while (true) {
			System.out.println("1. 전체 조회  2. 사용 시작  3. 사용 종료  0. 종료");
			System.out.print("메뉴 입력: ");
			int menu = scanner.nextInt();

			if (menu == 1) {
				show(lockers);

			} else if (menu == 2) {
				System.out.print("사물함 번호: ");
				int number = scanner.nextInt();
				start(lockers, number);

			} else if (menu == 3) {
				System.out.print("사물함 번호: ");
				int number = scanner.nextInt();
				end(lockers, number);

			} else if (menu == 0) {
				System.out.println("프로그램을 종료합니다.");
				break;

			} else {
				System.out.println("잘못된 메뉴입니다.");
			}
		}

		scanner.close();
	}

	// 전체 조회
	public static void show(int[] lockers) {
		for(int i = 0; i < lockers.length; i++){
			if(lockers[i] == 0 ){
				System.out.println((i + 1) + "번 사용가능");
			}else {
				System.out.println((i + 1) + "번 사용 중");
			}
		}
	}

	// 사용 시작
	public static void start(int[] lockers, int number) {
		int index = number -1;

		if(lockers[index] == 1) {
			System.out.println("이미 사용중");
		}else {
			lockers[index] = 1;
			System.out.println(number + "번 사용 시작");
		}
	}

	// 사용 종료
	public static void end(int[] lockers, int number) {
		int index = number - 1;

		if (lockers[index] == 0) {
			System.out.println("비어 있는 사물함입니다.");
		} else {
			lockers[index] = 0;
			System.out.println(number + "번 사물함 사용을 종료합니다.");
		}
	}
}