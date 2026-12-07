package jb01.pratice;

/**
 * 두수를 입력받고 입력받은수가 짝수, 홀수, 3의 배수를 판단하기
 */
public class NumberCheck {
    public static void main(String[] args) {
        int number = 10;

        if (number % 2 == 0) {
            System.out.println("짝수입니다.");
        }

        if (number % 2 == 1) {
            System.out.println("홀수입니다.");
        }

        if (number % 3 == 0) {
            System.out.println("3의 배수입니다.");
        }
    }
}
