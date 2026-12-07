package jb02.pratice;

/**
 * for 문을 이용하여 1단~9단을 출력하는 프로그램
 */
public class Example4 {
    public static void main(String[] args) {
        for(int i = 1; i <= 9; i++) {
            System.out.println("======================");
            System.out.println("[" + i + "단]");

            for (int j = 1; j <= 9; j++) {
                int sum = i * j;
                System.out.printf("%d * %d = %d\n", i, j, sum);
            }
        }
    }
}
