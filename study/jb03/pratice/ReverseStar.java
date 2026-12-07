package jb03.pratice;

public class ReverseStar {
    public static void main(String[] args) {
        int n = 5; // 높이

        for (int i = 1; i <= n; i++) {
            // 1. 공백 출력 (0, 1, 2, 3, 4개)
            for (int j = 1; j <= i - 1; j++) {
                System.out.print(" ");
            }
            // 2. 별 출력 (9, 7, 5, 3, 1개)
            for (int k = 1; k <= 2 * (n - i) + 1; k++) {
                System.out.print("*");
            }
            System.out.println(); // 줄바꿈
        }
    }
}
