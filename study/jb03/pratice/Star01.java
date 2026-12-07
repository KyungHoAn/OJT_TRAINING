package jb03.pratice;

/**
 * *로 피라미드 찍기
 */
public class Star01 {
    public static void main(String[] args) {
        int n = 5; // 높이

        for (int i = 1; i <= n; i++) {
            // 1. 공백 출력 (4, 3, 2, 1, 0개)
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // 2. 별 출력 (1, 3, 5, 7, 9개)
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println(); // 줄바꿈
        }
    }
}
