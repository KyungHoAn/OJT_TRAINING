package jb02.pratice;

/**
 * 두 수를 입력 받고 두 사이의 값의 합을 구하기
 */
public class Example3 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        int sum = 0;

        for (int i = a; i<=b; i++) {
            sum += i;
        }

        System.out.println(sum);
    }
}
