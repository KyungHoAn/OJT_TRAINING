package jb02.pratice;

/**
 * 문자열을 관리하는 String Array (String[][] text = new String[9][9])를 만들고
 * 구구단 문자열을 text Array에 저장하여 출력하는 예제
 */
public class Example5 {
    public static void main(String[] args) {
        String[][] text = new String[9][9];

        for (int i = 1; i <= 9; i++) {
            System.out.println("======================");
            System.out.println(i + "단을 출력합니다.");
            for (int j = 1; j <= 9; j++) {
                int a = i-1;
                int b = j-1;
                text[a][b] = i + " * " + j + " = " + (i * j);
                System.out.println(i + " * " + j + " = " + (i * j));
            }
        }
    }
}
