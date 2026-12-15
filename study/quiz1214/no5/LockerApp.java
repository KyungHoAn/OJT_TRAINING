package quiz1214.no5;

import java.util.Scanner;

public class LockerApp {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] lockers = {0, 1, 0, 0, 1, 0};

        LockerApp lockerApp = new LockerApp();
        System.out.println("1. 전체 조회  2. 사용 시작  3. 사용 종료  0. 종료");
        System.out.print("메뉴입력 ");
        int num = scanner.nextInt();
        if (num == 1){
            lockerApp.search(lockers);
        } else if (num == 2) {
            lockerApp.start(lockers);
        }else if (num == 3) {
            lockerApp.end(lockers);
        }else if (num == 0) {
            lockerApp.finish(lockers);
        }else {
            System.out.println("올바른 값을 입력 해주세요");
        }


    }


    public void search(int[] lockers) {
        for (int i = 0 ; i<lockers.length ; i++){
                if (lockers[i] == 0) {
                    System.out.println(i + 1 + " 번째 사물함의 상태는 " + lockers[i] + " 입니다 (사용 가능)");
                }else {
                    System.out.println(i + 1 + " 번째 사물함의 상태는 " + lockers[i] + " 입니다 (사용 중)");
                }
        }



    }

    public void start(int[] lockers){
        Scanner scanner = new Scanner(System.in);

        for (int i = 0 ; i<lockers.length ; i++){

                System.out.print("사물힘 번호 : " );
                int num2 = scanner.nextInt();
                if (num2 == 2 || num2 == 5){
                    System.out.println("이미 사용중인 사물함 입니다");

                } else if (num2<=6) {
                    System.out.println(num2 + " 번 사물함 사용을 시작합니다"  );
                    break;
                }else {
                    System.out.println("올바른 사물함을 입력 해주세요");
                }



        }


    }

    public void end(int[] lockers){
        Scanner scanner = new Scanner(System.in);

        for (int i = 0 ; i<lockers.length ; i++){

                System.out.print("사물힘 번호 : " );
                int num2 = scanner.nextInt();
                if (num2 == 2 || num2 == 5){
                    System.out.println(num2 + " 번 사물함 사용을 종료합니다");

                } else if (num2<=6) {
                    System.out.println(num2 + " 번 사물함은 사용 가능한 사물함 입니다"  );
                    break;
                }else {
                    System.out.println("올바른 사물함을 입력 해주세요");
                }

        }


    }


    public void finish(int[] lockers){
        System.out.println("프로그램 사용을 종료합니다");
    }




}
