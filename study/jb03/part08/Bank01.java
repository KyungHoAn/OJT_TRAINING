package jb03.part08;

/*
 * FileName : Bank01.java
 * :: 입력 받은 인자의 값에 따라 주거래 은행, 입금행위를 수행하는 Application
 */
public class Bank01 {

    ///Field
    int balance;
    int money;
    int command;
    String bankName;
    String userName;

    ///Constructor
    public Bank01() {
    }

    public Bank01(String s1, String s2) {
        bankName = s1;
        userName = s2;
    }

    public Bank01(String s1, String s2, String s3) {
        bankName = s1;
        userName = s2;
        command = Integer.parseInt(s3);
    }

    public Bank01(String s1, String s2, String s3, String s4) {
        bankName = s1;
        userName = s2;
        command = Integer.parseInt(s3);
        money = Integer.parseInt(s4);
    }

    ///Method
    public void deposit() {
        balance += money;
        System.out.println(money + "원 입금함.");
    }

    //==>현재의 금액을 display 하는 method
    public void displayMoney() {
        System.out.println("현재 잔고는 :" + balance + "입니다");
    }

    ///getter/setter method 생략

    ///main method
    public static void main(String[] args) {
        if (args.length < 2) {
            // 이미 만들어진 배열을 재할당하거나 새 배열을 만들어 대입할 때에는 new String[]{...} 을 사용해야함.
            // 가능: 선언과 동시에 초기화할 때만 가능
//            String[] sample = {"홀길동", "국민은행"};

            // 불가(컴파일 오류): 이미 선언된 변수 args에 나중에 다시 대입할 때는 타입 생략 불가
            //args = {"홀길동", "국민은행"};

            // 가능: 이미 선언된 변수에 새 배열을 만들어 넣을 때는 new String[]{...} 사용
            //args = new String[]{"홀길동", "국민은행"};

            args = new String[]{"홀길동", "국민은행", "1", "50000"};
        }

        //입력 data의 유효성 check
        if (args.length < 2) {
            System.out.println("[usage] :: java Bank [customerName][bankName][option][money] ");
            System.out.println("[usage] :: 인자값이 최소 2개가 필요합니다.");
            System.exit(0);
        }

        System.out.println(args[0] + "님의 주거래은행은 " + args[1] + "입니다.");
        Bank01 b = new Bank01();

        switch (args.length) {
            case 2:
                b = new Bank01(args[0], args[1]);
                break;
            case 4:
                b = new Bank01(args[0], args[1], args[2], args[3]);
                b.deposit();
                break;
            default:
                System.out.println("혹시 인자값이 너무 많거나, 적은것은 아닌지, 확인바래...");
                break;
        }

        b.displayMoney();

    } // end of main

} // end of class
