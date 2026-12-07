package jb03.pratice;

import java.util.Arrays;

/**
 * 입력받은 숫자 중 최댓값 최솟값 구하기
 */
public class NumberCheck {
    int[] numbers = {10, 20, 30, 40, 50};

    public static void main(String[] args) {
        NumberCheck numberCheck = new NumberCheck();

        int resultNum = 0;

        for (int number : numberCheck.numbers) {
            if (resultNum < number) {
                resultNum = number;
            }
        }

        System.out.println("최댓값:: " + resultNum);

        // 다른 방식
        System.out.println("====================");
        int max = Arrays.stream(numberCheck.numbers).max().getAsInt();
        System.out.println("max :: "+max);

        int min = Arrays.stream(numberCheck.numbers).min().getAsInt();
        System.out.println("min :: "+min);
    }
}
