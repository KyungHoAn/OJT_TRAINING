package jb02.pratice;

/**
 * 1단 ~ 9단을 입력 받은 단수를 출력하는 프로그램,
 * 입력값이 0이하이거나 10 이상인 경우 1~9까지의 값을 입력할것을 출력할 것.
 */
public class Example2 {
    public static void main(String[] args) {
        int number = 9;

        if(number <= 0 && number >= 10) {
            System.out.println("1~9까지의 값을 입력할 것");
        } else {
            for(int i = 1; i<=9; i++) {
                System.out.println(i + " * " + number + " = " + (i * number));
            }
        }
    }
}
