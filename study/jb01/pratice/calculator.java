package jb01.pratice;

/**
 * 두수를 입력받고 두수를 비교하여 더하기/빼기 예제
 * 첫번째 인수가 크면 빼고 / 적으면 더하기
 */
public class calculator {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        if (a > b) {
            System.out.println("첫번째 인수가 크기 때문에 : " + (a - b));
        }
        else {
            System.out.println("첫번째 인수가 직기 때문에 : " + (a + b));
        }
    }
}
